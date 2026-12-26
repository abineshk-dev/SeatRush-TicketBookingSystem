package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.Genre;
import com.SeatRush.TicketBookingSystem.model.Movies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MoviesRepo extends JpaRepository<Movies, Integer> {

    Optional<Movies> findByGenres_Id(Integer genreId);

    List<Movies> findDistinctByGenres_IdIn(List<Integer> ids);

}
