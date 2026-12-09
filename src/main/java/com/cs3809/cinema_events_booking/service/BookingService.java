package com.cs3809.cinema_events_booking.service;

import com.cs3809.cinema_events_booking.model.Booking;
import com.cs3809.cinema_events_booking.model.Showtime;
import com.cs3809.cinema_events_booking.model.User;
import com.cs3809.cinema_events_booking.repository.BookingRepository;
import com.cs3809.cinema_events_booking.repository.ShowtimeRepository;
import com.cs3809.cinema_events_booking.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ShowtimeRepository showtimeRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository,
                          ShowtimeRepository showtimeRepository,
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.showtimeRepository = showtimeRepository;
        this.userRepository = userRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Transactional
    public Booking createBooking(Long userId, Long showtimeId, int seatsBooked, String seatNumbers) {
        if (seatsBooked <= 0) {
            throw new IllegalArgumentException("Seats booked must be greater than zero.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));

        Showtime showtime = showtimeRepository.findById(showtimeId)
                .orElseThrow(() -> new IllegalArgumentException("Showtime not found with id: " + showtimeId));

        if (showtime.getAvailableSeats() < seatsBooked) {
            throw new IllegalStateException("Not enough available seats.");
        }

        BigDecimal ticketPrice = showtime.getItem().getTicketPrice();
        BigDecimal totalAmount = ticketPrice.multiply(BigDecimal.valueOf(seatsBooked));

        showtime.setAvailableSeats(showtime.getAvailableSeats() - seatsBooked);
        showtimeRepository.save(showtime);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShowtime(showtime);
        booking.setSeatsBooked(seatsBooked);
        booking.setSeatNumbers(seatNumbers);
        booking.setTotalAmount(totalAmount);
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with id: " + bookingId));

        if (!"CANCELLED".equalsIgnoreCase(booking.getStatus())) {
            Showtime showtime = booking.getShowtime();
            showtime.setAvailableSeats(showtime.getAvailableSeats() + booking.getSeatsBooked());
            showtimeRepository.save(showtime);

            booking.setStatus("CANCELLED");
            bookingRepository.save(booking);
        }

        return booking;
    }
}