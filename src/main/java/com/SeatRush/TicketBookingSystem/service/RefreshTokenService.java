package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.model.RefreshToken;
import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import com.SeatRush.TicketBookingSystem.repo.RefreshTokenRepo;
import com.SeatRush.TicketBookingSystem.repo.SeatRushRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;

@Service
public class RefreshTokenService {

    private final JwtService jwtService;
    private final RefreshTokenRepo refreshTokenRepo;
    private final SeatRushRepo seatRushRepo;

    public RefreshTokenService(
            JwtService jwtService, RefreshTokenRepo refreshTokenRepo, SeatRushRepo seatRushRepo) {
        this.jwtService = jwtService;
        this.refreshTokenRepo = refreshTokenRepo;
        this.seatRushRepo = seatRushRepo;
    }

    //generate random refresh token
    public String generateRandomToken() {
        byte[] randomToken = new byte[32];

        new SecureRandom().nextBytes(randomToken);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomToken);
    }

    //convert original token in sha-256
    public String hashTokenGeneration(String token) {
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }

    //create refresh token
    public String createRefreshToken(String userName) {
        SeatRushUser seatRushUser = seatRushRepo.findByUserName(userName);

        if(seatRushUser == null) throw new RuntimeException("user not found");

        String randomToken = generateRandomToken();
        String randomHash = hashTokenGeneration(randomToken);

        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setSeatRushUser(seatRushUser);
        refreshToken.setTokenHash(randomHash);
        refreshToken.setExpireAt(LocalDateTime.now().plusDays(30));
        refreshToken.setRevoked(false);

        refreshTokenRepo.save(refreshToken);

        return randomToken;
    }

    //validate refresher token
    public RefreshToken verifyRefreshToken(String token){
        String hashToken = hashTokenGeneration(token);

        RefreshToken refreshToken = refreshTokenRepo
                .findByTokenHash(hashToken)
                .orElseThrow(() -> new RuntimeException("invalid refresh token"));

        if(refreshToken.isRevoked()) {
            throw new RuntimeException("refresh token has been revoked");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiry = refreshToken.getExpireAt();

        if(!expiry.equals(now)) {
            throw new RuntimeException("token has been expired");
        }

        return refreshToken;
    }

    @Transactional
    public Map<String ,String > refreshAccessToken(String token) {

        RefreshToken oldToken = verifyRefreshToken(token);
        SeatRushUser seatRushUser = oldToken.getSeatRushUser();

        oldToken.setRevoked(true);
        refreshTokenRepo.save(oldToken);

        String newRefreshToken = createRefreshToken(seatRushUser.getUserName());

        String newAccessToken = jwtService.generateToken(seatRushUser.getUserName());

        Map<String, String> response = new HashMap<>();

        response.put("accessToken", newAccessToken);
        response.put("refreshToken", newRefreshToken);

        return response;
    }

}
