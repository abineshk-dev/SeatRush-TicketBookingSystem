package com.SeatRush.TicketBookingSystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ScreenRequestDto {

    @NotBlank(message = "Screen name is required")
    private String screenName;

    @NotBlank(message = "Screen type is required")
    private String screenType;

    @NotNull(message = "Theatre ID is required")
    private Integer theatreId;

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public String getScreenType() {
        return screenType;
    }

    public void setScreenType(String screenType) {
        this.screenType = screenType;
    }

    public Integer getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(Integer theatreId) {
        this.theatreId = theatreId;
    }
}
