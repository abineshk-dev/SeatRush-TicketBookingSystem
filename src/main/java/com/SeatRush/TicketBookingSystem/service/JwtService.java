package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    @Value("u2Ot9rNPnQUkQ29MA8aABGKhT4mgPLF/cbChcQMyFD0=")
    private String secretKey;

    public String generateToken(String userName) {
        String token = Jwts.builder()
                .subject(userName)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 10000 * 60 * 60))
                .signWith(getKey())
                .compact();

        return token;
    }

    public SecretKey getKey() {
       return Keys.hmacShaKeyFor(
               Base64.getDecoder().decode(secretKey)
       );
    }

    public String extractUserName(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }


    public boolean validateToken(String token, UserDetails userDetails) {
        String userName = extractUserName(token);
        return userName.equals(userDetails.getUsername());
    }
}
