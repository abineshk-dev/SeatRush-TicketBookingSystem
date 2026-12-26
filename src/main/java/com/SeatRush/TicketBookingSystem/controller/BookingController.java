package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Booking;
import com.SeatRush.TicketBookingSystem.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<Booking> getBooking(@PathVariable Integer bookingId, @RequestParam Integer userId) {
        return ResponseEntity.ok(
                bookingService.getBooking(bookingId, userId)
        );
    }

    @GetMapping("/myBookings")
    public ResponseEntity<List<Booking>> getMyBookings(@RequestParam Integer userId) {
        return ResponseEntity.ok(
                bookingService.getMyBookings(userId)
        );
    }

    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<Booking> cancelBooking(
            @PathVariable Integer bookingId,
            @RequestParam Integer userId) {

        return ResponseEntity.ok(
                bookingService.cancelBooking(bookingId, userId)
        );
    }




}
