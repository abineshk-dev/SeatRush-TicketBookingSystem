
package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.Event.BookingConfirmedEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BookingConfirmedEventConsumer {

    private final ObjectMapper objectMapper;

    public BookingConfirmedEventConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
            topics = "booking-events",
            groupId = "seatrush-ticket-service"
    )
    public void consumeBookingConfirmedEvent(String message) {

        try {
            BookingConfirmedEvent event =
                    objectMapper.readValue(
                            message,
                            BookingConfirmedEvent.class
                    );

            System.out.println("Booking confirmed event received!");
            System.out.println("Event ID: " + event.getEventId());
            System.out.println("Booking ID: " + event.getBookingId());
            System.out.println("Booking Reference: " + event.getBookingReference());
            System.out.println("User ID: " + event.getUserId());
            System.out.println("Show ID: " + event.getShowId());
            System.out.println("Total Amount: " + event.getTotalAmount());

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to process booking event", e
            );
        }
    }
}
