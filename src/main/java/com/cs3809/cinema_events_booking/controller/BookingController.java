package com.cs3809.cinema_events_booking.controller;

import com.cs3809.cinema_events_booking.model.Booking;
import com.cs3809.cinema_events_booking.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<Booking> getBookings(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return bookingService.getBookingsByUserId(userId);
        }
        return bookingService.getAllBookings();
    }

   @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Map<String, Object> payload) {
        try {
            if (payload == null || payload.get("userId") == null || payload.get("showtimeId") == null || payload.get("seatsBooked") == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "userId, showtimeId, and seatsBooked are required."));
            }

            Long userId = Long.parseLong(payload.get("userId").toString().trim());
            Long showtimeId = Long.parseLong(payload.get("showtimeId").toString().trim());
            int seatsBooked = Integer.parseInt(payload.get("seatsBooked").toString().trim());
            String seatNumbers = payload.get("seatNumbers") != null ? payload.get("seatNumbers").toString().trim() : "";

            if (seatsBooked <= 0) {
                return ResponseEntity.badRequest().body(Map.of("error", "Seats booked must be greater than zero."));
            }

            Booking created = bookingService.createBooking(userId, showtimeId, seatsBooked, seatNumbers);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (NumberFormatException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid numeric input format."));
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        try {
            Booking cancelled = bookingService.cancelBooking(id);
            return ResponseEntity.ok(cancelled);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}