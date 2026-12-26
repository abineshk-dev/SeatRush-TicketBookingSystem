package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class SeatLockedException extends RuntimeException {
    public SeatLockedException(String message) {
        super(message);
    }
}
