package com.cs3809.cinema_events_booking.controller;

import com.cs3809.cinema_events_booking.model.Item;
import com.cs3809.cinema_events_booking.model.Showtime;
import com.cs3809.cinema_events_booking.repository.ItemRepository;
import com.cs3809.cinema_events_booking.repository.ShowtimeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CatalogController {

    private final ItemRepository itemRepository;
    private final ShowtimeRepository showtimeRepository;

    public CatalogController(ItemRepository itemRepository, ShowtimeRepository showtimeRepository) {
        this.itemRepository = itemRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @GetMapping("/items")
    public List<Item> getItems(@RequestParam(required = false) String category) {
        if (category != null && !category.isBlank()) {
            return itemRepository.findByCategoryIgnoreCase(category);
        }
        return itemRepository.findAll();
    }

    @GetMapping("/showtimes")
    public List<Showtime> getShowtimes(@RequestParam(required = false) Long itemId) {
        if (itemId != null) {
            return showtimeRepository.findByItemId(itemId);
        }
        return showtimeRepository.findAll();
    }
}