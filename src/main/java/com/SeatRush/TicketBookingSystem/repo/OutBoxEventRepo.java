package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OutBoxEventRepo extends JpaRepository<OutboxEvent, Integer> {

    List<OutboxEvent> findByStatusOrderByCreatedAtAsc(String status);
}
