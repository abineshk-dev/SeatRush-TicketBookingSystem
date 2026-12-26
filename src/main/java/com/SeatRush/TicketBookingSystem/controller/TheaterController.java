package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Theatre;
import com.SeatRush.TicketBookingSystem.service.TheatreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Controller
public class TheaterController {

    private final TheatreService theatreService;

    public TheaterController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @PostMapping("/theatre")
    private ResponseEntity<Theatre> theatre(@RequestBody Theatre theatre) {
        return ResponseEntity.status(HttpStatus.CREATED).body(theatreService.addTheatre(theatre));
    }

    @GetMapping("/theatre")
    private ResponseEntity<List<Theatre>> allTheatre() {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(theatreService.getAllTheatre());
    }

    @GetMapping("/theatre/{id}")
    private ResponseEntity<Theatre> getTheatre(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK).body(theatreService.getTheatreById(id));
    }


}
