package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.Booking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Integer> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(
            """
    SELECT b FROM Booking b WHERE b.id = :bookingId
    """)
    Optional<Booking> findBooking(
            @Param("bookingId") Integer bookingId
    );


    Optional<Booking> findByIdAndUser_Id(
            Integer bookingId,
            Integer userId
    );

    List<Booking> findByUser_Id(Integer userId);

}
