package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.*;
import com.SeatRush.TicketBookingSystem.model.*;
import com.SeatRush.TicketBookingSystem.repo.BookingRepo;
import com.SeatRush.TicketBookingSystem.repo.SeatRushRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowSeatInventoryRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final ShowSeatInventoryRepo showSeatInventoryRepo;
    private final BookingRepo bookingRepo;
    private final SeatRushRepo seatRushRepo;
    private final ShowRepo showRepo;


    public BookingService(
            ShowSeatInventoryRepo showSeatInventoryRepo,
            BookingRepo bookingRepo,
            SeatRushRepo seatRushRepo,
            ShowRepo showRepo) {
        this.showSeatInventoryRepo = showSeatInventoryRepo;
        this.bookingRepo =  bookingRepo;
        this.seatRushRepo = seatRushRepo;
        this.showRepo = showRepo;
    }

    @Transactional
    public Booking creatingBooking(Integer showId, Integer userId, List<Integer> seatIds) {

        if(seatIds == null || seatIds.isEmpty())
            throw new SeatNotFoundException("select atleast one seat");

        if(new HashSet<>(seatIds).size() != seatIds.size())
            throw new SeatNotFoundException("duplicate seats are not allowed");

        List<ShowSeatInventory> inventories = showSeatInventoryRepo.findSeatsForUpdate(showId, seatIds);
        LocalDateTime now = LocalDateTime.now();
        BigDecimal totalAmount = BigDecimal.ZERO;


        if(inventories.size() != seatIds.size()) {
            throw new SeatNotFoundException("one or more seats not found");
        }

        for(ShowSeatInventory inventory : inventories) {
            if(inventory.getStatus() != SeatStatus.HELD) {
                throw new SeatLockedException("Seat is not under held");
            }

            if(inventory.getHeldBy() == null ||
            !inventory.getHeldBy().getId().equals(userId)) {
                throw new ShowSeatInventoryException("you dont own this seats");
            }

            if(inventory.getHoldExpiresAt() == null ||
            !inventory.getHoldExpiresAt().isAfter(now)) {
                throw new SeatNotFoundException("Seat hold has expired");
            }

            totalAmount = totalAmount.add(inventory.getPrice());
        }

        String bookingReference = "SR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        SeatRushUser user = seatRushRepo.findById(userId).orElseThrow(
                () -> new RuntimeException("User not found exception")
        );
        Shows shows = showRepo.findById(showId).orElseThrow(
                () -> new ShowNotFoundException("show not found")
        );

        Booking booking = new Booking();

        booking.setBookingReference(bookingReference);
        booking.setUser(user);
        booking.setShows(shows);
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus(BookingStatus.PENDING_PAYMENT);
        booking.setCreatedAt(now);
        booking.setUpdatedAt(now);

        List<BookingSeat> bookingSeats = new ArrayList<>();

        for(ShowSeatInventory inventory : inventories) {

            BookingSeat bookingSeat = new BookingSeat();

            bookingSeat.setBooking(booking);
            bookingSeat.setSeats(inventory.getSeat());
            bookingSeat.setPrice(inventory.getPrice());

            bookingSeats.add(bookingSeat);
        }

        booking.setBookingSeats(bookingSeats);

        return bookingRepo.save(booking);

    }


    @Transactional(readOnly = true)
    public Booking getBooking(Integer bookingId, Integer userId) {
        return bookingRepo.findByIdAndUser_Id(bookingId, userId).orElseThrow(
                () -> new BookingNotFoundException("Booking not found or you are not authorized to access it")
        );
    }

    @Transactional(readOnly = true)
    public List<Booking> getMyBookings(Integer userId) {
        return bookingRepo.findByUser_Id(userId);
    }

    @Transactional
    public Booking cancelBooking(Integer bookingId, Integer userId) {
        Booking booking = bookingRepo.findBooking(bookingId).orElseThrow(
                () -> new BookingNotFoundException("booking not found")
        );

        LocalDateTime now = LocalDateTime.now();

        if (!booking.getUser().getId().equals(userId)) {
            throw new BookingNotFoundException("Booking not found");
        }

        if (booking.getBookingStatus() != BookingStatus.CONFIRMED) {
            throw new BookingNotFoundException("Booking cannot be cancelled");
        }

        if (!now.isBefore(booking.getShows().getStartTime())) {
            throw new BookingNotFoundException("Show has already started");
        }

        List<Integer> seatIds = new ArrayList<>();

        for(BookingSeat bookingSeat : booking.getBookingSeats()) {
            seatIds.add(bookingSeat.getSeats().getId());
        }

        List<ShowSeatInventory> showSeatInventories = showSeatInventoryRepo.findSeatsForUpdate(booking.getShows().getId(), seatIds);

        if (showSeatInventories.size() != seatIds.size()) {
            throw new SeatNotFoundException("Some booking seats were not found");
        }

        for(ShowSeatInventory showSeatInventory : showSeatInventories) {
            if(showSeatInventory.getStatus() != SeatStatus.BOOKED) throw new SeatNotFoundException("seat is not booked");

            showSeatInventory.setStatus(SeatStatus.AVAILABLE);
            showSeatInventory.setHeldBy(null);
            showSeatInventory.setHoldExpiresAt(null);
            showSeatInventory.setUpdatedAt(now);
        }

        booking.setBookingStatus(BookingStatus.CANCELLED);
        booking.setUpdatedAt(now);
        return booking;
    }
}
