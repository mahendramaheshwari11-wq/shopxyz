package com.example.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviebooking.model.Show;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByTheatre_City(String city);
}
