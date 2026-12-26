package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface GenreRepo extends JpaRepository<Genre, Integer> {

}
