package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.model.OutboxEvent;
import com.SeatRush.TicketBookingSystem.repo.OutBoxEventRepo;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OutboxPublisherService {

    private final OutBoxEventRepo outboxEventRepo;
    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "booking-events";

    public OutboxPublisherService(
            OutBoxEventRepo outboxEventRepo,
            KafkaTemplate<String, String> kafkaTemplate
    ) {
        this.outboxEventRepo = outboxEventRepo;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 5000)
    public void publishPendingEvents() {

        List<OutboxEvent> pendingEvents = outboxEventRepo.findByStatusOrderByCreatedAtAsc("PENDING");

        for (OutboxEvent event : pendingEvents) {
            try {
                kafkaTemplate.send(
                        TOPIC,
                        event.getEventId(),
                        event.getPayload()
                ).get();

                event.setStatus("PUBLISHED");
                event.setPublishedAt(java.time.LocalDateTime.now());

                outboxEventRepo.save(event);

            } catch (Exception e) {
                System.err.println(
                        "Failed to publish event: " + event.getEventId()
                );
                e.printStackTrace();
            }
        }
    }
}
