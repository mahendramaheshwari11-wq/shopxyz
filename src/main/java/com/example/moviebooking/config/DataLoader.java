package com.example.moviebooking.config;

import org.springframework.context.annotation.*;
import org.springframework.boot.CommandLineRunner;
import com.example.moviebooking.model.*;
import com.example.moviebooking.repository.*;

import java.time.LocalDateTime;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            MovieRepository movieRepo,
            TheatreRepository theatreRepo,
            ShowRepository showRepo) {

        return args -> {

            Movie movie = new Movie();
            movie.setTitle("Interstellar");
            movie.setLanguage("English");
            movie.setGenre("Sci-Fi");
            movieRepo.save(movie);

            Theatre theatre = new Theatre();
            theatre.setName("PVR Koramangala");
            theatre.setCity("Bangalore");
            theatreRepo.save(theatre);

            Show show = new Show();
            show.setMovie(movie);
            show.setTheatre(theatre);
            show.setShowTime(LocalDateTime.now().withHour(15)); // Afternoon show
            show.setAvailableSeats(100);
            show.setPrice(200);
            showRepo.save(show);
        };
    }
}
