package com.SeatRush.TicketBookingSystem.dto.response;

public class TheatreResponseDto {

    private Integer id;
    private String name;
    private String address;
    private String state;
    private String pincode;

    public TheatreResponseDto() {
    }

    public TheatreResponseDto(Integer id, String name, String address,
                              String state, String pincode) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.state = state;
        this.pincode = pincode;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}
