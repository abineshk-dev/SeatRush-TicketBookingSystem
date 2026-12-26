package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class SeatNotFoundException extends RuntimeException {
    public SeatNotFoundException(String message) {
        super(message);
    }
}
