package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TheaterRepo extends JpaRepository<Theatre, Integer> {
    Optional<Theatre> findById(int id);
}
