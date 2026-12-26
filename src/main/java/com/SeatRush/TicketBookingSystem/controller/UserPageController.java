package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import com.SeatRush.TicketBookingSystem.service.RefreshTokenService;
import com.SeatRush.TicketBookingSystem.service.UserPageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@Controller
public class UserPageController {

    private final UserPageService userPageService;
    private final RefreshTokenService refreshTokenService;

    public UserPageController(UserPageService userPageService, RefreshTokenService refreshTokenService) {
        this.userPageService = userPageService;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/register")
    private ResponseEntity<SeatRushUser> register(@Valid @RequestBody SeatRushUser seatRushUser) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userPageService.registerUser(seatRushUser));
    }

    @GetMapping("/hello")
    private ResponseEntity<String> checking() {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userPageService.checkFlow());
    }

    @PostMapping("/login")
    private ResponseEntity<Map<String, String>> userLogin(@RequestBody SeatRushUser seatRushUser) {
        System.out.println("LOGIN CONTROLLER REACHED");
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userPageService.getLogin(seatRushUser));
    }

    @PostMapping("/refresh")
    private ResponseEntity<Map<String, String>> refresh(@RequestBody Map<String, String> request) {
        String token = request.get("refreshToken");
        return ResponseEntity.ok(refreshTokenService.refreshAccessToken(token));
    }
}
