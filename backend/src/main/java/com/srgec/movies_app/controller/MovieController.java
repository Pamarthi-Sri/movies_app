package com.srgec.movies_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srgec.movies_app.model.Movies;
import com.srgec.movies_app.service.MovieService;

@RestController
@CrossOrigin(origins = "*")

public class MovieController {
    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/movies")
    public List<Movies> getMovies(int page,int size) {
        return service.getMovies(page,size);

    }
}