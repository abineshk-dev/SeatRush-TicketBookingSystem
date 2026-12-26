package com.SeatRush.TicketBookingSystem.exceptionHandling;

public class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String message) {
        super(message);
    }
}
