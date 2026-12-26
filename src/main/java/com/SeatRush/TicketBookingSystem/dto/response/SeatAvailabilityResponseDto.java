package com.SeatRush.TicketBookingSystem.dto.response;

import com.SeatRush.TicketBookingSystem.model.SeatStatus;

import java.math.BigDecimal;

public class SeatAvailabilityResponseDto {

    private Integer seatId;
    private String rowLabel;
    private Integer seatNumber;
    private String seatType;
    private SeatStatus status;
    private BigDecimal price;

    public SeatAvailabilityResponseDto(Integer seatId, String rowLabel, Integer seatNumber, String seatType, SeatStatus status, BigDecimal price) {
        this.seatId = seatId;
        this.rowLabel = rowLabel;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.status = status;
        this.price = price;
    }

    public SeatAvailabilityResponseDto() {
    }

    public Integer getSeatId() {
        return seatId;
    }

    public void setSeatId(Integer seatId) {
        this.seatId = seatId;
    }

    public String getRowLabel() {
        return rowLabel;
    }

    public void setRowLabel(String rowLabel) {
        this.rowLabel = rowLabel;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String seatType) {
        this.seatType = seatType;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
