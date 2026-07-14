package com.example.movie;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.movie.MovieService;
import com.example.movie.MovieRepository;
import com.example.movie.Movie;

@RestController
public class MovieController {
    MovieService movieservice = new MovieService();

    @GetMapping("/movies")
    public ArrayList<Movie> getAllMovie() {
        return movieservice.getAllMovie();
    }

    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable("movieId") int movieId) {
        return movieservice.getMovieById(movieId);
    }

    @PostMapping("/movies")
    public Movie addMovie(@RequestBody Movie movie) {
        return movieservice.addMovie(movie);
    }

    @PutMapping("/movies/{movieId}")
    public Movie updateMovie(@PathVariable("movieId") int movieId, @RequestBody Movie movie) {
        return movieservice.updateMovie(movieId, movie);
    }

    @DeleteMapping("/movies/{movieId}")
    public void deleteMovie(@PathVariable("movieId") int movieId) {
        movieservice.deleteMovie(movieId);
    }
}