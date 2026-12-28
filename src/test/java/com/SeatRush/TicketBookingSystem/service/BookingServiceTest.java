package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.SeatLockedException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.SeatNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.ShowSeatInventoryException;
import com.SeatRush.TicketBookingSystem.model.*;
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
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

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


    @Test
    void shouldThrowExceptionWhenSeatIsNotHeld() {

        ShowSeatInventory inventory = new ShowSeatInventory();
        inventory.setStatus(SeatStatus.AVAILABLE);

        when(showSeatInventoryRepo.findSeatsForUpdate(1, Arrays.asList(101)))
                .thenReturn(Collections.singletonList(inventory));

        assertThrows(
                SeatLockedException.class,
                () -> bookingService.creatingBooking(1, 10, Arrays.asList(101))
        );

        verify(showSeatInventoryRepo)
                .findSeatsForUpdate(1, Arrays.asList(101));

        verifyNoInteractions(bookingRepo, seatRushRepo, showRepo);
    }


    @Test
    void shouldThrowExceptionWhenSeatIsHeldByAnotherUser() {

        SeatRushUser anotherUser = new SeatRushUser();
        anotherUser.setId(20);

        ShowSeatInventory inventory = new ShowSeatInventory();
        inventory.setStatus(SeatStatus.HELD);
        inventory.setHeldBy(anotherUser);

        when(showSeatInventoryRepo.findSeatsForUpdate(1, Arrays.asList(101)))
                .thenReturn(Collections.singletonList(inventory));

        assertThrows(
                ShowSeatInventoryException.class,
                () -> bookingService.creatingBooking(1, 10, Arrays.asList(101))
        );

        verify(showSeatInventoryRepo)
                .findSeatsForUpdate(1, Arrays.asList(101));

        verifyNoInteractions(bookingRepo, seatRushRepo, showRepo);
    }



    @Test
    void shouldThrowExceptionWhenSeatHoldHasExpired() {

        SeatRushUser user = new SeatRushUser();
        user.setId(10);

        ShowSeatInventory inventory = new ShowSeatInventory();
        inventory.setStatus(SeatStatus.HELD);
        inventory.setHeldBy(user);
        inventory.setHoldExpiresAt(LocalDateTime.now().minusMinutes(5));

        when(showSeatInventoryRepo.findSeatsForUpdate(1, Arrays.asList(101)))
                .thenReturn(Collections.singletonList(inventory));

        assertThrows(
                SeatNotFoundException.class,
                () -> bookingService.creatingBooking(1, 10, Arrays.asList(101))
        );

        verify(showSeatInventoryRepo)
                .findSeatsForUpdate(1, Arrays.asList(101));

        verifyNoInteractions(bookingRepo, seatRushRepo, showRepo);
    }



    @Test
    void shouldSuccessfullyCreateBooking() {

        // Arrange: Create user
        SeatRushUser user = new SeatRushUser();
        user.setId(10);

        // Arrange: Create show
        Shows show = new Shows();
        show.setId(1);

        // Arrange: Create seats
        Seats seat1 = new Seats();
        seat1.setId(101);

        Seats seat2 = new Seats();
        seat2.setId(102);

        // Arrange: Create seat inventories
        ShowSeatInventory inventory1 = new ShowSeatInventory();
        inventory1.setStatus(SeatStatus.HELD);
        inventory1.setHeldBy(user);
        inventory1.setHoldExpiresAt(LocalDateTime.now().plusMinutes(10));
        inventory1.setPrice(new BigDecimal("200.00"));
        inventory1.setSeat(seat1);

        ShowSeatInventory inventory2 = new ShowSeatInventory();
        inventory2.setStatus(SeatStatus.HELD);
        inventory2.setHeldBy(user);
        inventory2.setHoldExpiresAt(LocalDateTime.now().plusMinutes(10));
        inventory2.setPrice(new BigDecimal("250.00"));
        inventory2.setSeat(seat2);

        List<ShowSeatInventory> inventories =
                Arrays.asList(inventory1, inventory2);

        // Arrange: Mock repository responses
        when(showSeatInventoryRepo.findSeatsForUpdate(1, Arrays.asList(101, 102)))
                .thenReturn(inventories);

        when(seatRushRepo.findById(10))
                .thenReturn(Optional.of(user));

        when(showRepo.findById(1))
                .thenReturn(Optional.of(show));

        when(bookingRepo.save(any(Booking.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Booking result = bookingService.creatingBooking(
                1, 10, Arrays.asList(101, 102)
        );

        // Assert
        assertNotNull(result);
        assertNotNull(result.getBookingReference());
        assertTrue(result.getBookingReference().startsWith("SR-"));

        assertEquals(user, result.getUser());
        assertEquals(show, result.getShows());

        assertEquals(new BigDecimal("450.00"), result.getTotalAmount());

        assertEquals(BookingStatus.PENDING_PAYMENT, result.getBookingStatus());

        assertEquals(2, result.getBookingSeats().size());

        assertEquals(inventory1.getSeat(),
                result.getBookingSeats().get(0).getSeats());

        assertEquals(inventory2.getSeat(),
                result.getBookingSeats().get(1).getSeats());

        assertEquals(new BigDecimal("200.00"),
                result.getBookingSeats().get(0).getPrice());

        assertEquals(new BigDecimal("250.00"),
                result.getBookingSeats().get(1).getPrice());

        assertSame(result, result.getBookingSeats().get(0).getBooking());
        assertSame(result, result.getBookingSeats().get(1).getBooking());

        verify(bookingRepo).save(any(Booking.class));
    }


    @Test
    void shouldThrowExceptionWhenSeatHasNoOwner() {

        ShowSeatInventory inventory = new ShowSeatInventory();
        inventory.setStatus(SeatStatus.HELD);
        inventory.setHeldBy(null);
        inventory.setHoldExpiresAt(LocalDateTime.now().plusMinutes(10));

        when(showSeatInventoryRepo.findSeatsForUpdate(1, Arrays.asList(101)))
                .thenReturn(Collections.singletonList(inventory));

        assertThrows(
                ShowSeatInventoryException.class,
                () -> bookingService.creatingBooking(1, 10, Arrays.asList(101))
        );

        verify(showSeatInventoryRepo).findSeatsForUpdate(1, Arrays.asList(101));

        verifyNoInteractions(bookingRepo, seatRushRepo, showRepo);
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {

        SeatRushUser user = new SeatRushUser();
        user.setId(10);

        ShowSeatInventory inventory = new ShowSeatInventory();
        inventory.setStatus(SeatStatus.HELD);
        inventory.setHeldBy(user);
        inventory.setHoldExpiresAt(LocalDateTime.now().plusMinutes(10));
        inventory.setPrice(new BigDecimal("200.00"));

        when(showSeatInventoryRepo.findSeatsForUpdate(1, Arrays.asList(101)))
                .thenReturn(Collections.singletonList(inventory));

        when(seatRushRepo.findById(10))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> bookingService.creatingBooking(1, 10, Arrays.asList(101))
        );

        verify(seatRushRepo).findById(10);
        verifyNoInteractions(showRepo, bookingRepo);
    }

}
