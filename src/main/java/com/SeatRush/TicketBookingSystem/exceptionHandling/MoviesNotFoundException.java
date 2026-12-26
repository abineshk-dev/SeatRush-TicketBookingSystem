package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class MoviesNotFoundException extends RuntimeException {
    public MoviesNotFoundException(String message) {
        super(message);
    }
}
