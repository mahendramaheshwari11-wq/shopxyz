package com.example.moviebooking.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class NoOpSeatLockService extends SeatLockService {

    public NoOpSeatLockService() {
        super(null);
    }

    @Override
    public boolean lockShow(Long showId) {
        return true; // allow booking
    }

    @Override
    public void unlockShow(Long showId) {
        // do nothing
    }
}
