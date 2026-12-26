package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.GenreNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.MoviesNotFoundException;
import com.SeatRush.TicketBookingSystem.model.Genre;
import com.SeatRush.TicketBookingSystem.model.Movies;
import com.SeatRush.TicketBookingSystem.repo.GenreRepo;
import com.SeatRush.TicketBookingSystem.repo.MoviesRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoviesService {

    private final MoviesRepo moviesRepo;
    private final GenreRepo genreRepo;

    public MoviesService(MoviesRepo moviesRepo, GenreRepo genreRepo) {
        this.moviesRepo = moviesRepo;
        this.genreRepo = genreRepo;
    }

    public Movies addMovie(Movies movies) {

        List<Integer> genresIds = movies.getGenres()
                .stream()
                .map(Genre::getId)
                .toList();

        List<Genre> existingGenre = genreRepo.findAllById(genresIds);

        if(existingGenre.size() != genresIds.size()) {
            throw new GenreNotFoundException("one or more genre do not found");
        }

        movies.setGenres(existingGenre);

        return moviesRepo.save(movies);
    }

    public List<Movies> getAllMovies() {
        List<Movies> list = moviesRepo.findAll();
        if(list.isEmpty()) throw new MoviesNotFoundException("currently all movies are down");
        return list;
    }

    public Movies findByMovieId(int id) {
        return moviesRepo.findById(id).orElseThrow(
                () -> new MoviesNotFoundException("That Movie is currently not available")
        );
    }

    public void deleteMovieById(int id) {
         Movies movies = moviesRepo.findById(id).orElseThrow(
                 () -> new MoviesNotFoundException("movie does not exit")
         );

         moviesRepo.delete(movies);
    }

    public Movies updateMovie(int id, Movies updatedMovie) {
        Movies existingMovies = moviesRepo.findById(id).orElseThrow(
                () -> new MoviesNotFoundException("Movies does not exist")
        );

        existingMovies.setTitle(updatedMovie.getTitle());
        existingMovies.setDescription(updatedMovie.getDescription());
        existingMovies.setDuration(updatedMovie.getDuration());
        existingMovies.setLanguage(updatedMovie.getLanguage());
        existingMovies.setReleaseDate(updatedMovie.getReleaseDate());
        existingMovies.setCertification(updatedMovie.getCertification());
        existingMovies.setPosterUrl(updatedMovie.getPosterUrl());
        existingMovies.setStatus(updatedMovie.getStatus());

        List<Integer> genreIds = updatedMovie.getGenres()
                .stream()
                .map(Genre::getId)
                .toList();

        List<Genre> existingGenre = genreRepo.findAllById(genreIds);

        if(existingGenre.size() != genreIds.size()) {
            throw new GenreNotFoundException("one or more genre ids not founs");
        }
        existingMovies.setGenres(existingGenre);

        return moviesRepo.save(existingMovies);
    }

    public Movies getMovieByGenreId(int id) {
        return moviesRepo.findByGenres_Id(id).orElseThrow(
                () -> new MoviesNotFoundException("Movies with this genre not found")
        );
    }

    public List<Movies> getMovieByGenre(List<Integer> ids) {
        List<Movies> movies = moviesRepo.findDistinctByGenres_IdIn(ids);

        return movies.stream()
                .filter(movie -> {
                    List<Integer> movieGenreId = movie.getGenres()
                            .stream()
                            .map(Genre::getId)
                            .toList();

                    return movieGenreId.containsAll(ids);
                })
                .toList();
    }
}
