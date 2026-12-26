package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.model.Screens;
import com.SeatRush.TicketBookingSystem.model.Seats;
import com.SeatRush.TicketBookingSystem.repo.SeatsRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatsService {

    private final SeatsRepo seatsRepo;

    public SeatsService(SeatsRepo seatsRepo){
        this.seatsRepo = seatsRepo;
    }

    public void generateSeats(Screens savedScreen) {
        List<Seats> seats = new ArrayList<>();

        String[] rows = {"A", "B", "C", "D", "E"};

        for(String row : rows) {
            String seatType;

            if(row.equals("A") || row.equals("B")) {
                seatType = "REGULAR";
            } else if (row.equals("C") || row.equals("D")) {
                seatType = "PREMIUM";
            }else seatType = "RECLINER";

            for(int seatNumber = 1; seatNumber <= 10; seatNumber++) {
                Seats seat = new Seats();

                seat.setRowLabel(row);
                seat.setSeatNumber(seatNumber);
                seat.setSeatType(seatType);
                seat.setScreens(savedScreen);

                seats.add(seat);
            }
        }

        seatsRepo.saveAll(seats);
    }
}
