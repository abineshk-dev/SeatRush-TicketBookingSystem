package com.SeatRush.TicketBookingSystem.dto.request;

public class SeatHoldRequestDto {

    private Integer showId;
    private Integer seatId;

    public SeatHoldRequestDto(Integer showId, Integer seatId) {
        this.showId = showId;
        this.seatId = seatId;
    }

    public SeatHoldRequestDto() {
    }

    public Integer getShowId() {
        return showId;
    }

    public void setShowId(Integer showId) {
        this.showId = showId;
    }

    public Integer getSeatId() {
        return seatId;
    }

    public void setSeatId(Integer seatId) {
        this.seatId = seatId;
    }
}
