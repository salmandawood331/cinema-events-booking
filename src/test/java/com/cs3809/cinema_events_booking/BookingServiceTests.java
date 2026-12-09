package com.cs3809.cinema_events_booking;

import com.cs3809.cinema_events_booking.model.Booking;
import com.cs3809.cinema_events_booking.model.Showtime;
import com.cs3809.cinema_events_booking.model.User;
import com.cs3809.cinema_events_booking.repository.BookingRepository;
import com.cs3809.cinema_events_booking.repository.ShowtimeRepository;
import com.cs3809.cinema_events_booking.repository.UserRepository;
import com.cs3809.cinema_events_booking.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BookingServiceTests {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ShowtimeRepository showtimeRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    void createAndCancelBooking_updatesAvailableSeatsAndTotalAmount() {
        User user = userRepository.findAll().get(0);
        Showtime showtime = showtimeRepository.findAll().get(0);
        int initialSeats = showtime.getAvailableSeats();
        BigDecimal expectedTotal = showtime.getItem().getTicketPrice().multiply(BigDecimal.valueOf(2));

        Booking created = bookingService.createBooking(user.getId(), showtime.getId(), 2, "B1,B2");

        assertNotNull(created.getId());
        assertEquals("CONFIRMED", created.getStatus());
        assertEquals(0, expectedTotal.compareTo(created.getTotalAmount()));
        assertEquals(initialSeats - 2, showtimeRepository.findById(showtime.getId()).orElseThrow().getAvailableSeats());

        Booking cancelled = bookingService.cancelBooking(created.getId());
        assertEquals("CANCELLED", cancelled.getStatus());
        assertEquals(initialSeats, showtimeRepository.findById(showtime.getId()).orElseThrow().getAvailableSeats());
        assertTrue(bookingRepository.findById(created.getId()).isPresent());
    }

    @Test
    void createBooking_moreThanAvailableSeats_throwsException() {
        User user = userRepository.findAll().get(0);
        Showtime showtime = showtimeRepository.findAll().get(0);
        int tooManySeats = showtime.getAvailableSeats() + 10;

        assertThrows(IllegalStateException.class, () ->
                bookingService.createBooking(user.getId(), showtime.getId(), tooManySeats, "Z1")
        );
    }

    @Test
    void createBooking_zeroOrNegativeSeats_throwsException() {
        User user = userRepository.findAll().get(0);
        Showtime showtime = showtimeRepository.findAll().get(0);

        assertThrows(IllegalArgumentException.class, () ->
                bookingService.createBooking(user.getId(), showtime.getId(), 0, "A1")
        );
    }
}