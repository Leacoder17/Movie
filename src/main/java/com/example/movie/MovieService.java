
package com.example.movie;

import com.example.movie.Movie;
import com.example.movie.MovieRepository;
import com.example.movie.MovieController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.*;

// Do not modify the below code

public class MovieService implements MovieRepository {

    private static HashMap<Integer, Movie> movieList = new HashMap<>();

    public MovieService() {
        movieList.put(1, new Movie(1, "Avengers: Endgame", "Robert Downey Jr."));
        movieList.put(2, new Movie(2, "Avatar", "Sam Worthington"));
        movieList.put(3, new Movie(3, "Titanic", "Leonardo DiCaprio"));
        movieList.put(4, new Movie(4, "Star Wars: The Force Awakens", "Daisy Ridley"));
        movieList.put(5, new Movie(5, "Jurassic World", "Chris Pratt"));
    }

    // Do not modify the above code
    int uniqueId = 6;

    @Override
    public ArrayList<Movie> getAllMovie() {
        Collection<Movie> collectedMovie = movieList.values();
        ArrayList<Movie> movieLists = new ArrayList<>(collectedMovie);
        return movieLists;
    }

    @Override
    public Movie getMovieById(int movieId) {
        Movie wantedMovie = movieList.get(movieId);
        if (wantedMovie == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            return wantedMovie;
        }
    }

    @Override
    public Movie addMovie(Movie movie) {
        movie.setMovieId(uniqueId);
        Movie addMovies = movieList.put(uniqueId, movie);
        Movie returnMovie = movieList.get(uniqueId);
        uniqueId += 1;
        return returnMovie;
    }

    @Override
    public Movie updateMovie(int movieId, Movie movie) {
        Movie wanted = movieList.get(movieId);
        if (wanted == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        if (movie.getMovieName() != null) {
            wanted.setMovieName(movie.getMovieName());
        }
        if (movie.getLeadActor() != null) {
            wanted.setLeadActor(movie.getLeadActor());
        }
        return wanted;
    }

    @Override
    public void deleteMovie(int movieId) {
        Movie deleteWanted = movieList.get(movieId);
        if (deleteWanted == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        } else {
            movieList.remove(movieId);
            throw new ResponseStatusException(HttpStatus.NO_CONTENT);
        }
    }

}
