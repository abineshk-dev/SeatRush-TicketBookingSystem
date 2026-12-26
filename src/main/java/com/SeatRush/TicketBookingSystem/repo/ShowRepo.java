package com.SeatRush.TicketBookingSystem.repo;

import com.SeatRush.TicketBookingSystem.model.Seats;
import com.SeatRush.TicketBookingSystem.model.Shows;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowRepo extends JpaRepository<Shows, Integer> {

    List<Shows> findByMovies_Id(Integer id);

    List<Shows> findByScreens_Id(Integer id);

    List<Seats> findByScreensId(Integer id);


    @Modifying
    @Query("""
        UPDATE Shows s
        SET s.showStatus = 'COMPLETED'
        WHERE s.showStatus = 'ONGOING'
        AND s.endTime <= :now
    """)
    int markShowsAsCompleted(@Param("now") LocalDateTime now);

    @Modifying
    @Query("""
    UPDATE Shows s
    SET s.showStatus = 'ONGOING'
    WHERE s.showStatus = 'SCHEDULED'
    AND s.startTime <= :now
""")
    int markShowsAsOngoing(@Param("now") LocalDateTime now);
}
