package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeatRushRepo extends JpaRepository<SeatRushUser, Integer> {
    SeatRushUser findByUserName(String userName);

}
