package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(String message) {
        super(message);
    }
}
