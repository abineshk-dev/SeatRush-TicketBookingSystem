package com.SeatRush.TicketBookingSystem.controller;

import com.SeatRush.TicketBookingSystem.model.Payment;
import com.SeatRush.TicketBookingSystem.model.PaymentMethod;
import com.SeatRush.TicketBookingSystem.model.PaymentStatus;
import com.SeatRush.TicketBookingSystem.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {


    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    @PostMapping("/{bookingId}/process")
    public ResponseEntity<Payment> processPayment(
            @PathVariable Integer bookingId,
            @RequestParam PaymentMethod paymentMethod,
            @RequestParam PaymentStatus paymentStatus,
            @RequestHeader("Idempotency-Key") String idempotencyKey) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.processPayment(bookingId, paymentMethod, paymentStatus, idempotencyKey));
    }

}
