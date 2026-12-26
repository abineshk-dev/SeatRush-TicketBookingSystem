package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.exceptionHandling.SeatNotFoundException;
import com.SeatRush.TicketBookingSystem.exceptionHandling.ShowSeatInventoryException;
import com.SeatRush.TicketBookingSystem.model.*;
import com.SeatRush.TicketBookingSystem.repo.SeatRushRepo;
import com.SeatRush.TicketBookingSystem.repo.SeatsRepo;
import com.SeatRush.TicketBookingSystem.repo.ShowSeatInventoryRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ShowSeatInventoryService {

    private final SeatsRepo seatsRepo;
    private final ShowSeatInventoryRepo showSeatInventoryRepo;
    private final SeatRushRepo seatRushRepo;

    public ShowSeatInventoryService(SeatsRepo seatsRepo, ShowSeatInventoryRepo showSeatInventoryRepo, SeatRushRepo seatRushRepo) {
        this.seatsRepo = seatsRepo;
        this.showSeatInventoryRepo = showSeatInventoryRepo;
        this.seatRushRepo = seatRushRepo;
    }


    public void generateInventory(Shows savedShow) {
        Integer screenId = savedShow.getScreens().getId();

        List<Seats> seats = seatsRepo.findByScreens_Id(screenId);

        if(seats.isEmpty()) {
            throw new ShowSeatInventoryException("cannot schedule a show : screen has no seats");
        }
        List<ShowSeatInventory> inventories = new ArrayList<>();

        for(Seats curSeat : seats) {
            ShowSeatInventory inventory = new ShowSeatInventory();
            inventory.setShow(savedShow);
            inventory.setSeat(curSeat);
            String seatType = curSeat.getSeatType();

            BigDecimal surCharger = switch (seatType) {
                case "REGULAR" -> BigDecimal.ZERO;
                case "PREMIUM" -> BigDecimal.valueOf(50);
                case "RECLINER" -> BigDecimal.valueOf(100);
                default -> throw new ShowSeatInventoryException("Invalid Seat type : " + seatType);
            };
            inventory.setPrice(savedShow.getBasePrice().add(surCharger));
            inventory.setStatus(SeatStatus.AVAILABLE);
            inventory.setCreatedAt(LocalDateTime.now());
            inventory.setUpdatedAt(LocalDateTime.now());

            inventories.add(inventory);
        }

        showSeatInventoryRepo.saveAll(inventories);
    }

    public List<ShowSeatInventory> getAllShowSeatsInventory(int screenId) {
        List<ShowSeatInventory> showSeatInventories = showSeatInventoryRepo.findByShow_Id(screenId);
        if(showSeatInventories.isEmpty()) {
            throw new RuntimeException("This screenId seats are currently down");
        }
        return showSeatInventories;
    }

    @Transactional
    public void holdSeat(Integer showId, Integer seatId, Integer userId){

        ShowSeatInventory inventory =
                showSeatInventoryRepo.findSeatsForUpdate(showId, seatId).
                        orElseThrow(() -> new ShowSeatInventoryException("Seat not found"));



        LocalDateTime now = LocalDateTime.now();

        if(inventory.getStatus() == SeatStatus.HELD) {

            if(inventory.getHoldExpiresAt().isAfter(now)) {
                throw new SeatNotFoundException("seat is currently under held");
            }

            inventory.setStatus(SeatStatus.AVAILABLE);
            inventory.setHeldBy(null);
            inventory.setHoldExpiresAt(null);
        }

        if(inventory.getStatus() != SeatStatus.AVAILABLE) {
            throw new SeatNotFoundException("seat is not available");
        }

        SeatRushUser user = seatRushRepo.findById(userId).orElseThrow(
                () -> new RuntimeException("user does not exist")
        );

        inventory.setHeldBy(user);

        inventory.setStatus(SeatStatus.HELD);

        LocalDateTime newNow = LocalDateTime.now();
        inventory.setHoldExpiresAt(now.plusMinutes(10));

        inventory.setUpdatedAt(newNow);
    }
}
