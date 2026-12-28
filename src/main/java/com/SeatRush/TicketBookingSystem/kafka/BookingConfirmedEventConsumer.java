
package com.SeatRush.TicketBookingSystem.kafka;

import com.SeatRush.TicketBookingSystem.Event.BookingConfirmedEvent;
import com.SeatRush.TicketBookingSystem.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BookingConfirmedEventConsumer {

    private final ObjectMapper objectMapper;
    private final NotificationService notificationService;

    public BookingConfirmedEventConsumer(
            ObjectMapper objectMapper,
            NotificationService notificationService) {

        this.objectMapper = objectMapper;
        this.notificationService = notificationService;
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

            notificationService.createBookingConfirmation(event);

            System.out.println(
                    "Notification created for booking: "
                            + event.getBookingReference()
            );

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to process booking confirmation event",
                    e
            );
        }
    }
}
