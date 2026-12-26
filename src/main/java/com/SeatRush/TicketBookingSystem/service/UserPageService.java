package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.model.Role;
import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import com.SeatRush.TicketBookingSystem.repo.SeatRushRepo;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserPageService {

    private final SeatRushRepo seatRushRepo;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public UserPageService(
            SeatRushRepo seatRushRepo,
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            RefreshTokenService refreshTokenService) {
        this.seatRushRepo = seatRushRepo;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }
    public SeatRushUser registerUser(@Valid SeatRushUser seatRushUser) {
        seatRushUser.setPassword(encoder.encode(seatRushUser.getPassword()));
        seatRushUser.setRole(Role.CUSTOMER);
        return seatRushRepo.save(seatRushUser);
    }

    public String checkFlow() {
        return "not fine";
    }

    public Map<String, String> getLogin(SeatRushUser seatRushUser) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        seatRushUser.getUserName(),
                        seatRushUser.getPassword()
                )
        );

        if(!authentication.isAuthenticated()) {
            throw new RuntimeException("user not authenticated");
        }

        String accessToken = jwtService.generateToken(seatRushUser.getUserName());
        String refreshToken = refreshTokenService.createRefreshToken(seatRushUser.getUserName());

        Map<String, String> response = new HashMap<>();

        response.put("accessToken", accessToken);
        response.put("refreshToken", refreshToken);

        return response;
    }
}
