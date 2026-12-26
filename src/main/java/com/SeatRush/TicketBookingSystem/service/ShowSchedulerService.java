package com.SeatRush.TicketBookingSystem.service;

import com.SeatRush.TicketBookingSystem.repo.ShowRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ShowSchedulerService {

    private final ShowRepo showRepo;

    public ShowSchedulerService(ShowRepo showRepo) {
        this.showRepo = showRepo;
    }

    private static final Logger log =
            LoggerFactory.getLogger(ShowSchedulerService.class);

    @Scheduled(fixedDelay = 60000)
    @Transactional
    public void updateShowStatus(){
        LocalDateTime now = LocalDateTime.now();

        int ongoing = showRepo.markShowsAsOngoing(now);
        int completed = showRepo.markShowsAsCompleted(now);

        log.info("Shows moved to ONGOING: {}", ongoing);
        log.info("Shows moved to COMPLETED: {}", completed);


    }

}
