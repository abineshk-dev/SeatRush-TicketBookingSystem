package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class ShowNotFoundException extends RuntimeException {
    public ShowNotFoundException(String message) {
        super(message);
    }
}
