package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.GenreNotFoundException;
import com.SeatRush.TicketBookingSystem.model.Genre;
import com.SeatRush.TicketBookingSystem.repo.GenreRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    private final GenreRepo genreRepo;

    public GenreService(GenreRepo genreRepo) {
        this.genreRepo = genreRepo;
    }

    public Genre addGenre(Genre genre) {
        return genreRepo.save(genre);
    }

    public List<Genre> getAllGenre() {
        List<Genre> genres = genreRepo.findAll();
        if(genres.isEmpty()) throw new GenreNotFoundException("No genre found");
        return genres;
    }

    public Genre findById(int id) {
        return genreRepo.findById(id).orElseThrow(
                () -> new GenreNotFoundException("Genre not found")
        );
    }

    public void deleteById(int id) {
        genreRepo.deleteById(id);
    }
}
