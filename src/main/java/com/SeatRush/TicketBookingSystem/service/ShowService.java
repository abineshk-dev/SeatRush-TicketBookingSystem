package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.dto.request.ShowRequestDto;
import com.SeatRush.TicketBookingSystem.dto.response.SeatAvailabilityResponseDto;
import com.SeatRush.TicketBookingSystem.dto.response.ShowResponseDto;
import com.SeatRush.TicketBookingSystem.exceptionHandling.MoviesNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.ScreenNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.SeatNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.ShowNotFoundException;
import com.SeatRush.TicketBookingSystem.model.*;
import com.SeatRush.TicketBookingSystem.repo.MoviesRepo;
import com.SeatRush.TicketBookingSystem.repo.ScreenRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowSeatInventoryRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowService {

    private final ShowRepo showRepo;
    private final MoviesRepo moviesRepo;
    private final ScreenRepo screenRepo;
    private final ShowSeatInventoryService showSeatInventoryService;
    private final ShowSeatInventoryRepo showSeatInventoryRepo;

    public ShowService(ShowRepo showRepo, ShowSeatInventoryService showSeatInventoryService, MoviesRepo moviesRepo, ScreenRepo screenRepo, ShowSeatInventoryRepo showSeatInventoryRepo) {
        this.showRepo = showRepo;
        this.showSeatInventoryService = showSeatInventoryService;
        this.moviesRepo = moviesRepo;
        this.screenRepo = screenRepo;
        this.showSeatInventoryRepo = showSeatInventoryRepo;
    }


    @Transactional
    public ShowResponseDto addShow(ShowRequestDto showRequestDto) {
        List<Shows> shows1 = showRepo.findByScreens_Id(showRequestDto.getScreenId());

        Movies movie = moviesRepo.findById(showRequestDto.getMovieId()).orElseThrow(
                () -> new MoviesNotFoundException("movie with this id dont exits")
        );

        Screens screen = screenRepo.findById(showRequestDto.getScreenId()).orElseThrow(
                () -> new ScreenNotFoundException("screen with this id dont exits")
        );

        for(Shows shows2 : shows1) {
            if(showRequestDto.getStartTime().isBefore(shows2.getEndTime()) &&
            showRequestDto.getEndTime().isAfter(shows2.getStartTime())) {
                throw new ShowNotFoundException("show timing is overlapping with existing show");
            }
        }

        Shows show = new Shows();


        show.setShowStatus(ShowStatus.SCHEDULED);
        show.setMovies(movie);
        show.setScreens(screen);
        show.setStatus(showRequestDto.getStatus());
        show.setStartTime(showRequestDto.getStartTime());
        show.setEndTime(showRequestDto.getEndTime());
        show.setBasePrice(showRequestDto.getBasePrice());

        Shows savedShow = showRepo.save(show);
        showSeatInventoryService.generateInventory(savedShow);


        ShowResponseDto response = new ShowResponseDto(
                savedShow.getId(),
                savedShow.getMovies().getId(),
                savedShow.getMovies().getTitle(),
                savedShow.getScreens().getId(),
                savedShow.getScreens().getScreenName(),
                savedShow.getScreens().getScreenType(),
                savedShow.getScreens().getTheatre().getName(),
                savedShow.getStartTime(),
                savedShow.getEndTime(),
                savedShow.getBasePrice(),
                savedShow.getStatus(),
                savedShow.getShowStatus()
        );

        return response;
    }

    public List<ShowResponseDto> getAllShow() {
        List<Shows> shows = showRepo.findAll();
        List<ShowResponseDto> showResponseDtos = new ArrayList<>();

        for(Shows shows1 : shows) {
            ShowResponseDto showResponseDto = new ShowResponseDto();
            showResponseDto.setId(shows1.getId());
            showResponseDto.setTheatreName(shows1.getScreens().getTheatre().getName());
            showResponseDto.setMovieId(shows1.getMovies().getId());
            showResponseDto.setMovieTitle(shows1.getMovies().getTitle());
            showResponseDto.setScreenId(shows1.getScreens().getId());
            showResponseDto.setScreenName(shows1.getScreens().getScreenName());
            showResponseDto.setScreenType(shows1.getScreens().getScreenType());
            showResponseDto.setBasePrice(shows1.getBasePrice());
            showResponseDto.setStartTime(shows1.getStartTime());
            showResponseDto.setEndTime(shows1.getEndTime());
            showResponseDto.setStatus(shows1.getStatus());
            showResponseDto.setShowStatus(shows1.getShowStatus());
            showResponseDtos.add(showResponseDto);
        }

        if(shows.isEmpty()) throw new ShowNotFoundException("show not exist");

        return showResponseDtos;
    }

    public ShowResponseDto findShowByItsId(int id) {
       Shows shows = showRepo.findById(id).orElseThrow(
               () -> new ShowNotFoundException("show with this id dont exits")
       );

        ShowResponseDto showResponseDto = new ShowResponseDto();
        showResponseDto.setId(shows.getId());
        showResponseDto.setTheatreName(shows.getScreens().getTheatre().getName());
        showResponseDto.setMovieId(shows.getMovies().getId());
        showResponseDto.setMovieTitle(shows.getMovies().getTitle());
        showResponseDto.setScreenId(shows.getScreens().getId());
        showResponseDto.setScreenName(shows.getScreens().getScreenName());
        showResponseDto.setScreenType(shows.getScreens().getScreenType());
        showResponseDto.setMovieTitle(shows.getMovies().getTitle());
        showResponseDto.setBasePrice(shows.getBasePrice());
        showResponseDto.setStartTime(shows.getStartTime());
        showResponseDto.setEndTime(shows.getEndTime());
        showResponseDto.setStatus(shows.getStatus());

        return showResponseDto;
    }


    public List<ShowResponseDto> findShowByItsMovieId(int id) {
        List<Shows> shows = showRepo.findByMovies_Id(id);
        if(shows.isEmpty()) throw new ShowNotFoundException("shows with this movie id dont exist");

        List<ShowResponseDto> showResponseDtos = new ArrayList<>();

        for(Shows shows1 : shows) {
            ShowResponseDto showResponseDto = new ShowResponseDto();
            showResponseDto.setId(shows1.getId());
            showResponseDto.setTheatreName(shows1.getScreens().getTheatre().getName());
            showResponseDto.setMovieId(shows1.getMovies().getId());
            showResponseDto.setMovieTitle(shows1.getMovies().getTitle());
            showResponseDto.setScreenId(shows1.getScreens().getId());
            showResponseDto.setScreenName(shows1.getScreens().getScreenName());
            showResponseDto.setScreenType(shows1.getScreens().getScreenType());
            showResponseDto.setMovieTitle(shows1.getMovies().getTitle());
            showResponseDto.setBasePrice(shows1.getBasePrice());
            showResponseDto.setStartTime(shows1.getStartTime());
            showResponseDto.setEndTime(shows1.getEndTime());
            showResponseDto.setStatus(shows1.getStatus());
            showResponseDtos.add(showResponseDto);
        }
        return showResponseDtos;
    }

    public List<ShowResponseDto> findShowByItsScreenId(int id) {
        List<Shows> shows = showRepo.findByScreens_Id(id);

        if(shows.isEmpty()) throw new ShowNotFoundException("show with this screen id dont exist");

        List<ShowResponseDto> showResponseDtos = new ArrayList<>();
        for(Shows shows1 : shows) {
            ShowResponseDto showResponseDto = new ShowResponseDto();
            showResponseDto.setId(shows1.getId());
            showResponseDto.setTheatreName(shows1.getScreens().getTheatre().getName());
            showResponseDto.setMovieId(shows1.getMovies().getId());
            showResponseDto.setMovieTitle(shows1.getMovies().getTitle());
            showResponseDto.setScreenId(shows1.getScreens().getId());
            showResponseDto.setScreenName(shows1.getScreens().getScreenName());
            showResponseDto.setScreenType(shows1.getScreens().getScreenType());
            showResponseDto.setMovieTitle(shows1.getMovies().getTitle());
            showResponseDto.setBasePrice(shows1.getBasePrice());
            showResponseDto.setStartTime(shows1.getStartTime());
            showResponseDto.setEndTime(shows1.getEndTime());
            showResponseDto.setStatus(shows1.getStatus());
            showResponseDtos.add(showResponseDto);
        }
        return showResponseDtos;
    }

    public Shows updateTheShow(Shows shows) {
        Shows shows1 = showRepo.findById(shows.getId()).orElseThrow(
                () -> new ShowNotFoundException("show dont with this id exist")
        );

        shows1.setMovies(shows.getMovies());
        shows1.setScreens(shows.getScreens());
        shows1.setStartTime(shows.getStartTime());
        shows1.setEndTime(shows.getEndTime());
        shows1.setBasePrice(shows.getBasePrice());
        shows1.setStatus(shows.getStatus());

        return showRepo.save(shows1);
    }


    public void deleteShowById(int id) {
        showRepo.deleteById(id);
    }

    public List<SeatAvailabilityResponseDto> getAllAvailableSeats(int id) {
        List<ShowSeatInventory> inventories = showSeatInventoryRepo.findByShow_Id(id);
        if(inventories.isEmpty()) {
            throw new ShowNotFoundException("life seats are currently down");
        }

        List<SeatAvailabilityResponseDto> responseList = new ArrayList<>();

        for(ShowSeatInventory inventory : inventories) {
            Seats seats = inventory.getSeat();

            SeatAvailabilityResponseDto dto = new SeatAvailabilityResponseDto();

            dto.setSeatId(seats.getId());
            dto.setRowLabel(seats.getRowLabel());
            dto.setSeatNumber(seats.getSeatNumber());
            dto.setSeatType(seats.getSeatType());
            dto.setStatus(inventory.getStatus());
            dto.setPrice(inventory.getPrice());

            responseList.add(dto);
        }

        return responseList;

    }

}
