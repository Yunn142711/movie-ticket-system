package com.ticket.controller;

import com.ticket.entity.Movie;

import com.ticket.repository.MovieRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/movies")

@CrossOrigin

public class MovieController {

    @Autowired

    private MovieRepository movieRepository;

    @GetMapping

    public List<Movie> getAllMovies() {

        return movieRepository.findAll();

    }

    @PostMapping

    public Movie addMovie(@RequestBody Movie movie) {

        return movieRepository.save(movie);

    }

    @DeleteMapping("/{id}")

    public void deleteMovie(@PathVariable Long id) {

        movieRepository.deleteById(id);

    }

}
 