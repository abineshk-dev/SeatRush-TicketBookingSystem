package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.Screens;
import com.SeatRush.TicketBookingSystem.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScreenRepo extends JpaRepository<Screens, Integer> {

    List<Screens> findByTheatre(Theatre theatre);
}
