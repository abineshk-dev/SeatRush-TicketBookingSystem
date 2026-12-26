package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Genre;
import com.SeatRush.TicketBookingSystem.service.GenreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/genre")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @PostMapping
    private ResponseEntity<Genre> addGenre(@RequestBody Genre genre) {
        return ResponseEntity.status(HttpStatus.CREATED).body(genreService.addGenre(genre));
    }

    @GetMapping
    private ResponseEntity<List<Genre>> getALlGenre() {
        return ResponseEntity.status(HttpStatus.FOUND).body(genreService.getAllGenre());
    }

    @GetMapping("/{id}")
    private ResponseEntity<Genre> getById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(genreService.findById(id));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> deleteById(@PathVariable int id) {
        genreService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}

