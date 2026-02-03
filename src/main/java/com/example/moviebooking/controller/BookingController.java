package com.example.moviebooking.controller;

import org.springframework.web.bind.annotation.*;
import com.example.moviebooking.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/{showId}")
    public String book(@PathVariable Long showId, @RequestParam int seats) {
        double amount = bookingService.bookTickets(showId, seats);
        return "Booking successful. Payable Amount = " + amount;
    }
}
