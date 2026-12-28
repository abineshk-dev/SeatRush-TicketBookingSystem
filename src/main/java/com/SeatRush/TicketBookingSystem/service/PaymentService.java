
package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.Event.BookingConfirmedEvent;
import com.SeatRush.TicketBookingSystem.exceptionHandling.PaymentFailedException;
import com.SeatRush.TicketBookingSystem.kafka.OutboxEventService;
import com.SeatRush.TicketBookingSystem.model.*;
import com.SeatRush.TicketBookingSystem.repo.BookingRepo;
import com.SeatRush.TicketBookingSystem.repo.PaymentRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowSeatInventoryRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final BookingRepo bookingRepo;
    private final PaymentRepo paymentRepo;
    private final ShowSeatInventoryRepo showSeatInventoryRepo;
    private final OutboxEventService outboxEventService;

    public PaymentService(
            BookingRepo bookingRepo,
            PaymentRepo paymentRepo,
            ShowSeatInventoryRepo showSeatInventoryRepo,
            OutboxEventService outboxEventService
    ) {
        this.bookingRepo = bookingRepo;
        this.paymentRepo = paymentRepo;
        this.showSeatInventoryRepo = showSeatInventoryRepo;
        this.outboxEventService = outboxEventService;
    }

    @Transactional
    public Payment processPayment(
            Integer bookingId,
            PaymentMethod paymentMethod,
            PaymentStatus paymentStatus,
            String idempotencyKey
    ) {

        Booking booking = bookingRepo.findBooking(bookingId).orElseThrow(
                () -> new RuntimeException("Booking not found")
        );

        Optional<Payment> existingPayment =
                paymentRepo.findByIdempotencyKey(idempotencyKey);

        if (existingPayment.isPresent()) {
            Payment existing = existingPayment.get();

            if (!existing.getBooking().getId().equals(bookingId) ||
                    existing.getPaymentMethod() != paymentMethod) {
                throw new PaymentFailedException(
                        "Idempotency key reused with different request"
                );
            }

            return existing;
        }

        if (booking.getBookingStatus() != BookingStatus.PENDING_PAYMENT) {
            throw new PaymentFailedException(
                    "Payment not initiated or already completed"
            );
        }

        if (booking.getBookingSeats() == null ||
                booking.getBookingSeats().isEmpty()) {
            throw new PaymentFailedException("Booking has no seats");
        }

        // Extract physical seats
        List<Integer> seatIds = new ArrayList<>();

        for (BookingSeat bookingSeat : booking.getBookingSeats()) {
            seatIds.add(bookingSeat.getSeats().getId());
        }

        // Lock the corresponding show-seat inventory records
        List<ShowSeatInventory> inventoryList =
                showSeatInventoryRepo.findSeatsForUpdate(
                        booking.getShows().getId(),
                        seatIds
                );

        // Ensure every requested seat has an inventory record
        if (inventoryList.size() != seatIds.size()) {
            throw new PaymentFailedException(
                    "Some seats inventory records are missing"
            );
        }

        LocalDateTime now = LocalDateTime.now();

        for (ShowSeatInventory inventory : inventoryList) {

            if (inventory.getStatus() != SeatStatus.HELD) {
                throw new PaymentFailedException("seat not under held");
            }

            if (inventory.getHeldBy() == null ||
                    !inventory.getHeldBy().getId().equals(
                            booking.getUser().getId()
                    )) {
                throw new PaymentFailedException(
                        "Seat is not held by this customer"
                );
            }

            if (inventory.getHoldExpiresAt() == null ||
                    !inventory.getHoldExpiresAt().isAfter(now)) {
                throw new PaymentFailedException(
                        "seat hold has expired"
                );
            }
        }

        Payment payment = new Payment();

        payment.setBooking(booking);
        payment.setAmount(booking.getTotalAmount());
        payment.setIdempotencyKey(idempotencyKey);
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus(PaymentStatus.INITIATED);

        payment.setTransactionReference(UUID.randomUUID().toString());

        payment.setCreatedAt(now);
        payment.setUpdatedAt(now);
        payment.setPaidAt(null);

        paymentRepo.save(payment);

        if (paymentStatus == PaymentStatus.SUCCESS) {

            payment.setPaidAt(now);
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
            payment.setUpdatedAt(now);

            booking.setBookingStatus(BookingStatus.CONFIRMED);
            booking.setUpdatedAt(now);

            for (ShowSeatInventory inventory : inventoryList) {

                inventory.setStatus(SeatStatus.BOOKED);
                inventory.setHeldBy(null);
                inventory.setHoldExpiresAt(null);
                inventory.setUpdatedAt(now);

            }

            // Create the booking-confirmed event
            BookingConfirmedEvent event = new BookingConfirmedEvent(
                    UUID.randomUUID().toString(),
                    booking.getId(),
                    booking.getBookingReference(),
                    booking.getUser().getId(),
                    booking.getShows().getId(),
                    booking.getTotalAmount(),
                    now
            );

            // Save event in the same database transaction
            outboxEventService.saveBookingConfirmedEvent(event);

        } else {

            payment.setPaymentStatus(PaymentStatus.FAILED);
            payment.setUpdatedAt(now);

            booking.setBookingStatus(BookingStatus.FAILED);
            booking.setUpdatedAt(now);

            for (ShowSeatInventory inventory : inventoryList) {

                inventory.setStatus(SeatStatus.AVAILABLE);
                inventory.setHeldBy(null);
                inventory.setHoldExpiresAt(null);
                inventory.setUpdatedAt(now);

            }
        }

        return payment;
    }
}
