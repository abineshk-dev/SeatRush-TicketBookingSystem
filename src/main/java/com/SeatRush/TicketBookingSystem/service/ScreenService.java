package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.ScreenNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.TheaterNotFoundException;
import com.SeatRush.TicketBookingSystem.model.Screens;
import com.SeatRush.TicketBookingSystem.model.Theatre;
import com.SeatRush.TicketBookingSystem.repo.ScreenRepo;
import com.SeatRush.TicketBookingSystem.repo.TheaterRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepo screenRepo;
    private final TheaterRepo theaterRepo;
    private final SeatsService seatsService;
    public ScreenService(ScreenRepo screenRepo, TheaterRepo theaterRepo, SeatsService seatsService) {
        this.screenRepo = screenRepo;
        this.theaterRepo = theaterRepo;
        this.seatsService = seatsService;
    }

    @Transactional
    public Screens addScreens(int id, Screens screens) {
        Theatre theatre = theaterRepo.findById(id).orElseThrow(
                () -> new TheaterNotFoundException("Theatre does not found")
        );
        screens.setTheatre(theatre);
        Screens savedScreen = screenRepo.save(screens);
        seatsService.generateSeats(savedScreen);
        return savedScreen;
    }

    public List<Screens> getALlScreenByTheatreId(int theatreId) {
        Theatre theatre = theaterRepo.findById(theatreId).orElseThrow(
                () -> new TheaterNotFoundException("Theatre does not found")
        );
        List<Screens> list = screenRepo.findByTheatre(theatre);
        return list;
    }

    public Screens getScreenById(int screenId) {
       return screenRepo.findById(screenId).orElseThrow(
               () -> new ScreenNotFoundException("screen id does not exit")
       );
    }
}
