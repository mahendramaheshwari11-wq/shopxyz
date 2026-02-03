package com.example.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviebooking.model.Theatre;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {}
