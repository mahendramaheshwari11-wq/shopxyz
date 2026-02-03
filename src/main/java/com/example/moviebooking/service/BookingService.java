package com.example.moviebooking.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.moviebooking.repository.ShowRepository;

@Service
public class BookingService {

    private final ShowRepository showRepository;
    private final SeatLockService seatLockService;

    public BookingService(ShowRepository showRepository,
                          SeatLockService seatLockService) {
        this.showRepository = showRepository;
        this.seatLockService = seatLockService;
    }

    @Transactional
    public double bookTickets(Long showId, int seats) {

        // 1️⃣ Acquire Redis lock
        if (!seatLockService.lockShow(showId)) {
            throw new RuntimeException("Seats are being booked by another user. Try again.");
        }

        try {
            var show = showRepository.findById(showId).orElseThrow();

            if (show.getAvailableSeats() < seats) {
                throw new RuntimeException("Not enough seats available");
            }

            show.setAvailableSeats(show.getAvailableSeats() - seats);

            double total = seats * show.getPrice();

            // 🎁 Offer 1: 50% off 3rd ticket
            if (seats >= 3) {
                total -= show.getPrice() * 0.5;
            }

            // 🎁 Offer 2: 20% off afternoon shows
            if (show.getShowTime().getHour() < 16) {
                total *= 0.8;
            }

            return total;

        } finally {
            // 2️⃣ Always release lock
            seatLockService.unlockShow(showId);
        }
    }
}
