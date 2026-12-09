package com.cs3809.cinema_events_booking.repository;

import com.cs3809.cinema_events_booking.model.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    List<Showtime> findByItemId(Long itemId);
}