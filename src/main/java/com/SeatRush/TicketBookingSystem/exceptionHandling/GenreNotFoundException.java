package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class GenreNotFoundException extends RuntimeException {
    public GenreNotFoundException(String message) {
        super(message);
    }
}
