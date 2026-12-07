package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {

    @GetMapping("/movies")
    public String getAllMovies() {
        return "Displaying all movies";
    }

    @GetMapping("/movies/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Movie ID: " + id;
    }

    @GetMapping("/movies/genre")
    public String getMoviesByGenre(@RequestParam String genre) {
        return "Movie Genre: " + genre;
    }

    @PostMapping("/movies")
    public String addMovie(@RequestBody Movie movie) {
        return "Movie Added Successfully: " + movie.getName();
    }

    @PutMapping("/movies/{id}")
    public String updateMovie(@PathVariable int id, @RequestBody Movie movie) {
        return "Movie Updated Successfully. ID: " + id + ", Name: " + movie.getName() + ", Director: " + movie.getDirector() + ", Genre: " + movie.getGenre() + ", Rating: " + movie.getRating();
    }

    @DeleteMapping("/movies/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie Deleted Successfully. ID: " + id;
    }
}