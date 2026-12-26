package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Booking;
import com.SeatRush.TicketBookingSystem.service.BookingService;
import com.SeatRush.TicketBookingSystem.service.ShowSeatInventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/api/{showId}/seats")
public class ShowSeatInventoryController {

    private final ShowSeatInventoryService showSeatInventoryService;
    private final BookingService bookingService;

    public ShowSeatInventoryController(ShowSeatInventoryService showSeatInventoryService, BookingService bookingService) {
        this.showSeatInventoryService = showSeatInventoryService;
        this.bookingService = bookingService;
    }


    @PostMapping("/{seatId}/hold")
    public ResponseEntity<Void> holdSeat(
            @PathVariable Integer showId,
            @PathVariable Integer seatId,
            @RequestParam Integer userId) {

        showSeatInventoryService.holdSeat(showId, seatId, userId);
        return ResponseEntity.ok().build();
    }


    @PostMapping("/booking")
    public ResponseEntity<?> createBooking(
            @PathVariable Integer showId,
            @RequestParam Integer userId,
            @RequestBody List<Integer> seatIds) {

        Booking booking = bookingService.creatingBooking(showId, userId, seatIds);

        return ResponseEntity.ok(booking);
    }



}
