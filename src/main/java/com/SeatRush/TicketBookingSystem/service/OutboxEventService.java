
package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.Event.BookingConfirmedEvent;
import com.SeatRush.TicketBookingSystem.model.OutboxEvent;
import com.SeatRush.TicketBookingSystem.repo.OutBoxEventRepo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OutboxEventService {

    private final OutBoxEventRepo outboxEventRepo;
    private final ObjectMapper objectMapper;

    public OutboxEventService(
            OutBoxEventRepo outboxEventRepo,
            ObjectMapper objectMapper) {
        this.outboxEventRepo = outboxEventRepo;
        this.objectMapper = objectMapper;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void saveBookingConfirmedEvent(BookingConfirmedEvent event) {

        try {
            OutboxEvent outboxEvent = new OutboxEvent();

            outboxEvent.setEventId(event.getEventId());
            outboxEvent.setEventType("BOOKING_CONFIRMED");
            outboxEvent.setAggregateType("BOOKING");
            outboxEvent.setAggregateId(
                    String.valueOf(event.getBookingId())
            );
            outboxEvent.setPayload(
                    objectMapper.writeValueAsString(event)
            );
            outboxEvent.setStatus("PENDING");
            outboxEvent.setCreatedAt(event.getOccurredAt());

            outboxEventRepo.save(outboxEvent);

        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Failed to serialize booking event", e
            );
        }
    }
}
