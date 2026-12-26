package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.dto.request.ShowRequestDto;
import com.SeatRush.TicketBookingSystem.dto.response.SeatAvailabilityResponseDto;
import com.SeatRush.TicketBookingSystem.dto.response.ShowResponseDto;
import com.SeatRush.TicketBookingSystem.model.Shows;
import com.SeatRush.TicketBookingSystem.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }


    @PostMapping
    private ResponseEntity<ShowResponseDto> addShows(@Valid @RequestBody ShowRequestDto showRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(showService.addShow(showRequestDto));
    }

    @GetMapping
    private ResponseEntity<List<ShowResponseDto>> getAllShows() {
        return ResponseEntity.status(HttpStatus.FOUND).body(showService.getAllShow());
    }

    @GetMapping("/{id}")
    private ResponseEntity<ShowResponseDto> getShowById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(showService.findShowByItsId(id));
    }

    @GetMapping("/movie/{id}")
    private ResponseEntity<List<ShowResponseDto>> getShowByMovieId(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(showService.findShowByItsMovieId(id));
    }

    @GetMapping("/screen/{id}")
    private ResponseEntity<List<ShowResponseDto>> getShowByScreenId(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(showService.findShowByItsScreenId(id));
    }

    @PutMapping()
    private ResponseEntity<Shows> updateShow(@RequestBody Shows shows) {
        return ResponseEntity.status(HttpStatus.OK).body(showService.updateTheShow(shows));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> deleteShow(@PathVariable int id) {
        showService.deleteShowById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{screenId}/seats")
    private ResponseEntity<List<SeatAvailabilityResponseDto>> getSeatAvailability(@PathVariable int screenId){
        return ResponseEntity.status(HttpStatus.FOUND).body(showService.getAllAvailableSeats(screenId));
    }



}
