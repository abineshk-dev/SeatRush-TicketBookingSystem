package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.SeatNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertThrows;


@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class BookingServiceIntegrationTest {


    @Autowired
    private BookingService bookingService;

    @Test
    void shouldThrowExceptionWhenSeatsAreNotFoundInDatabase(){
        assertThrows(
                SeatNotFoundException.class,
                () -> bookingService.creatingBooking(
                        999, 10, Arrays.asList(101, 102)
                )
        );
    }

}
