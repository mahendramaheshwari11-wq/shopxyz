package com.example.moviebooking.controller;

import org.springframework.web.bind.annotation.*;
import com.example.moviebooking.repository.ShowRepository;
import com.example.moviebooking.model.Show;
import java.util.List;

@RestController
@RequestMapping("/api/browse")
public class BrowseController {

    private final ShowRepository showRepository;

    public BrowseController(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @GetMapping("/city/{city}")
    public List<Show> browseByCity(@PathVariable String city) {
        return showRepository.findByTheatre_City(city);
    }
}
