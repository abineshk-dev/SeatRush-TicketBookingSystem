package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.TheaterNotFoundException;
import com.SeatRush.TicketBookingSystem.model.Theatre;
import com.SeatRush.TicketBookingSystem.repo.TheaterRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    private final TheaterRepo theaterRepo;
    public TheatreService(TheaterRepo theaterRepo) {
        this.theaterRepo = theaterRepo;
    }
    public Theatre addTheatre(Theatre theatre) {
        return theaterRepo.save(theatre);
    }

    public List<Theatre> getAllTheatre() {
        List<Theatre> list = theaterRepo.findAll();
        if(list.isEmpty()) {
            throw new TheaterNotFoundException("Theaters are currently down");
        }
        return list;
    }

    public Theatre getTheatreById(int id) {
       return theaterRepo.findById(id).orElseThrow(
               ()-> new TheaterNotFoundException("Theatre with this id does not exits")
       );
    }
}
