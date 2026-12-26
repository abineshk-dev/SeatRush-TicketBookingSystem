package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Screens;
import com.SeatRush.TicketBookingSystem.service.ScreenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Controller
public class ScreenController {
    private final ScreenService screenService;

    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping("/theatre/{theatreId}/screens")
    private ResponseEntity<Screens> addScreens(@PathVariable int theatreId, @RequestBody Screens screens) {
        return ResponseEntity.status(HttpStatus.CREATED).body(screenService.addScreens(theatreId, screens));
    }

    @GetMapping("/theatre/{theatreId}/screens")
    private ResponseEntity<List<Screens>> getAllScreenById(@PathVariable int theatreId) {
        return ResponseEntity.status(HttpStatus.OK).body(screenService.getALlScreenByTheatreId(theatreId));
    }

    @GetMapping("/screens/{screenId}")
    private ResponseEntity<Screens> getScreen(@PathVariable int screenId) {
        return ResponseEntity.status(HttpStatus.OK).body(screenService.getScreenById(screenId));
    }

}
