package com.SeatRush.TicketBookingSystem.customSecurityFlow;

import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import com.SeatRush.TicketBookingSystem.repo.SeatRushRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyOwnUserDetailService implements UserDetailsService {

    private final SeatRushRepo seatRushRepo;

    public MyOwnUserDetailService(SeatRushRepo seatRushRepo){
        this.seatRushRepo = seatRushRepo;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SeatRushUser seatRushUser = seatRushRepo.findByUserName(username);
        if(seatRushUser == null) throw new UsernameNotFoundException("user not found");
        return new SeatRushUserPrinciple(seatRushUser);
    }
}
