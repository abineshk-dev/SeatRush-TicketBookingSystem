package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.ShowSeatInventory;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShowSeatInventoryRepo extends JpaRepository<ShowSeatInventory, Integer> {

    List<ShowSeatInventory> findByShow_Id(Integer id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT s FROM ShowSeatInventory s 
            WHERE s.show.id = :showId
            AND s.seat.id = :seatId
    """)
    Optional<ShowSeatInventory> findSeatsForUpdate(
            @Param("showId") Integer showId, @Param("seatId") Integer seatId
    );


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           SELECT s from ShowSeatInventory s 
           WHERE s.show.id = :showId
           AND s.seat.id IN :seatIds
           ORDER by s.seat.id
    """)
    List<ShowSeatInventory> findSeatsForUpdate(
            @Param("showId") Integer showId,
            @Param("seatIds") List<Integer> seatIds
    );


}
