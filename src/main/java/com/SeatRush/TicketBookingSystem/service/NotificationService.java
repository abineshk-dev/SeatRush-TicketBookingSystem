
package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.Event.BookingConfirmedEvent;
import com.SeatRush.TicketBookingSystem.model.Notification;
import com.SeatRush.TicketBookingSystem.repo.NotificationRepo;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class NotificationService {

    private final NotificationRepo notificationRepo;

    public NotificationService(NotificationRepo notificationRepo) {
        this.notificationRepo = notificationRepo;
    }

    @Transactional
    public void createBookingConfirmation(
            BookingConfirmedEvent event) {

        if (notificationRepo.existsByEventId(event.getEventId())) {
            return;
        }

        Notification notification = new Notification();

        notification.setEventId(event.getEventId());
        notification.setUserId(event.getUserId());
        notification.setBookingId(event.getBookingId());
        notification.setMessage(
                "Your booking " + event.getBookingReference()
                + " is confirmed! Enjoy your movie."
        );
        notification.setRead(false);
        notification.setCreatedAt(LocalDateTime.now());

        try {
            notificationRepo.saveAndFlush(notification);
        } catch (DataIntegrityViolationException e) {
            if (notificationRepo.existsByEventId(event.getEventId())) {
                // Duplicate event: notification already exists.
                return;
            }

            throw e;
        }
    }
}
