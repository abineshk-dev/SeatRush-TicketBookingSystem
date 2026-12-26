package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Movies;
import com.SeatRush.TicketBookingSystem.service.MoviesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/movies")
public class MoviesController {

    private final MoviesService moviesService;

    public MoviesController(MoviesService moviesService){
        this.moviesService = moviesService;
    }

    @PostMapping
    private ResponseEntity<Movies> addMovies(@RequestBody Movies movies) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moviesService.addMovie(movies));
    }

    @GetMapping
    private ResponseEntity<List<Movies>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(moviesService.getAllMovies());
    }

    @GetMapping("/{id}")
    private ResponseEntity<Movies> getMovie(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(moviesService.findByMovieId(id));
    }

    @PutMapping("/{id}")
    private ResponseEntity<Movies> updateMovie(@PathVariable int id, @RequestBody Movies movies) {
        return ResponseEntity.status(HttpStatus.OK).body(moviesService.updateMovie(id, movies));
    }

    @GetMapping("/genre/{id}")
    private ResponseEntity<Movies> getMovieByGenre(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(moviesService.getMovieByGenreId(id));
    }

    @GetMapping("/genres")
    private ResponseEntity<List<Movies>> getMoviesByGenres(@RequestParam List<Integer> ids) {
        return ResponseEntity.status(HttpStatus.FOUND).body(moviesService.getMovieByGenre(ids));
    }


    @DeleteMapping("/{id}")
    private ResponseEntity<Void> deleteMovie(@PathVariable int id) {
        moviesService.deleteMovieById(id);
        return ResponseEntity.noContent().build();
    }


}
