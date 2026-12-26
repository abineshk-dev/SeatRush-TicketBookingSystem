package com.SeatRush.TicketBookingSystem.dto.response;

public class ScreenResponseDto {

    private Integer id;
    private String screenName;
    private String screenType;
    private boolean status;
    private Integer theatreId;
    private String theatreName;

    public ScreenResponseDto() {
    }

    public ScreenResponseDto(Integer id, String screenName, String screenType,
                             boolean status, Integer theatreId, String theatreName) {
        this.id = id;
        this.screenName = screenName;
        this.screenType = screenType;
        this.status = status;
        this.theatreId = theatreId;
        this.theatreName = theatreName;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Integer getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(Integer theatreId) {
        this.theatreId = theatreId;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }
}
