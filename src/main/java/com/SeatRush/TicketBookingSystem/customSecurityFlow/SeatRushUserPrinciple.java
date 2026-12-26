package com.SeatRush.TicketBookingSystem.customSecurityFlow;

import com.SeatRush.TicketBookingSystem.model.SeatRushUser;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import javax.swing.*;
import java.util.Collection;
import java.util.List;


public class SeatRushUserPrinciple implements UserDetails {

    private final SeatRushUser seatRushUser;

    public SeatRushUserPrinciple(SeatRushUser seatRushUser) {
        this.seatRushUser = seatRushUser;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + seatRushUser.getRole()));
    }

    @Override
    public @Nullable String getPassword() {
        return seatRushUser.getPassword();
    }

    @Override
    public String getUsername() {
        return seatRushUser.getUserName();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
