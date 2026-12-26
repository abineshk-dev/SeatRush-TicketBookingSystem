package com.SeatRush.TicketBookingSystem.Event;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingConfirmedEvent {

    private String eventId;
    private Integer bookingId;
    private String bookingReference;
    private Integer userId;
    private Integer showId;
    private BigDecimal totalAmount;
    private LocalDateTime occurredAt;

    public BookingConfirmedEvent() {
    }

    public BookingConfirmedEvent(
            String eventId,
            Integer bookingId,
            String bookingReference,
            Integer userId,
            Integer showId,
            BigDecimal totalAmount,
            LocalDateTime occurredAt) {

        this.eventId = eventId;
        this.bookingId = bookingId;
        this.bookingReference = bookingReference;
        this.userId = userId;
        this.showId = showId;
        this.totalAmount = totalAmount;
        this.occurredAt = occurredAt;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public void setBookingReference(String bookingReference) {
        this.bookingReference = bookingReference;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getShowId() {
        return showId;
    }

    public void setShowId(Integer showId) {
        this.showId = showId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }
}
