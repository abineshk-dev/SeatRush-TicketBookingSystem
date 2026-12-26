package com.SeatRush.TicketBookingSystem.exceptionHandling;

import com.SeatRush.TicketBookingSystem.model.ShowSeatInventory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionalHandling {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String >> handleValidException(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(TheaterNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleTheaterNotFoundException(
            TheaterNotFoundException exception
    ){
        Map<String, String> error = Map.of(
                "error", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ScreenNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleScreenNotFoundException(
            ScreenNotFoundException exception
    ){
        Map<String, String> error = Map.of(
                "error", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MoviesNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleMoviesNotFoundException(
            MoviesNotFoundException exception
    ) {
        Map<String, String> error = Map.of(
                "error", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(GenreNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleGenreNotFoundException(
        GenreNotFoundException exception
    ){
        Map<String, String> error = Map.of(
                "error", exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ShowNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleShowNotFoundException(ShowNotFoundException e) {
        Map<String, String> error = Map.of(
                "error", e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(SeatNotFoundException.class)
    public ResponseEntity<Map<String, String >> handleSeatNotFoundException(SeatNotFoundException e) {
        Map<String, String> error = Map.of(
                "error", e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ShowSeatInventoryException.class)
    public ResponseEntity<Map<String, String>> handleShowSeatInventoryException(ShowSeatInventoryException e) {
        Map<String, String> error = Map.of(
                "error", e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(SeatLockedException.class)
    public ResponseEntity<Map<String, String>> handleSeatLockedException(SeatLockedException e) {
        Map<String, String> error = Map.of(
                "error", e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(PaymentFailedException.class)
    public ResponseEntity<Map<String, String>> handlePaymentFailedException(PaymentFailedException e) {
        Map<String, String> error = Map.of(
                "error", e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(BookingNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleBookingNotFoundException(BookingNotFoundException e) {
        Map<String, String> error = Map.of(
                "error", e.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }



}
