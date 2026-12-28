package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.SeatNotFoundException;
import com.SeatRush.TicketBookingSystem.repo.BookingRepo;
import com.SeatRush.TicketBookingSystem.repo.SeatRushRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowSeatInventoryRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertThrows;


@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private ShowSeatInventoryRepo showSeatInventoryRepo;

    @Mock
    private BookingRepo bookingRepo;

    @Mock
    private SeatRushRepo seatRushRepo;

    @Mock
    private ShowRepo showRepo;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void shouldThrowExceptionWhenSeatListIsEmpty() {

        assertThrows(
                SeatNotFoundException.class,
                () -> bookingService.creatingBooking(
                        1, 10, Collections.emptyList()
                )
        );

        verifyNoInteractions(
                showSeatInventoryRepo,
                bookingRepo,
                seatRushRepo,
                showRepo
        );

    }

    @Test
    void shouldThrowExceptionWhenDuplicateSeatsAreProvided() {

        assertThrows(
                SeatNotFoundException.class,
                () -> bookingService.creatingBooking(
                        1, 10, Arrays.asList(101, 102, 101)
                )
        );

        verifyNoInteractions(
                showSeatInventoryRepo,
                bookingRepo,
                seatRushRepo,
                showRepo
        );
    }

    @Test
    void shouldThrowExceptionWhenSeatListIsNull() {

        assertThrows(
                SeatNotFoundException.class,
                () -> bookingService.creatingBooking(1, 10, null)
        );

        verifyNoInteractions(
                showSeatInventoryRepo,
                bookingRepo,
                seatRushRepo,
                showRepo
        );
    }

    @Test
    void shouldThrowExceptionWhenSomeSeatsAreNotFound() {

        when(showSeatInventoryRepo.findSeatsForUpdate(
                1, Arrays.asList(101, 102)
        )).thenReturn(Collections.emptyList());

        assertThrows(
                SeatNotFoundException.class,
                () -> bookingService.creatingBooking(
                        1, 10, Arrays.asList(101, 102)
                )
        );

        verify(showSeatInventoryRepo).findSeatsForUpdate(
                1, Arrays.asList(101, 102)
        );

        verifyNoInteractions(
                bookingRepo,
                seatRushRepo,
                showRepo
        );
    }

}
