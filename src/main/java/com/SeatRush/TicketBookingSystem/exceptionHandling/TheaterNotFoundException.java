package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class TheaterNotFoundException extends RuntimeException {
    public TheaterNotFoundException(String message) {
        super(message);
    }
}
