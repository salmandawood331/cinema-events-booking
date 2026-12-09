package com.cs3809.cinema_events_booking.repository;

import com.cs3809.cinema_events_booking.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByCategoryIgnoreCase(String category);
}