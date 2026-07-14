package com.example.movie;

import java.util.*;
import com.example.movie.Movie;
import com.example.movie.MovieController;
import com.example.movie.MovieService;

public interface MovieRepository {
    ArrayList<Movie> getAllMovie();

    Movie getMovieById(int movieId);

    Movie addMovie(Movie movie);

    Movie updateMovie(int movieId, Movie movie);

    void deleteMovie(int movieId);
}