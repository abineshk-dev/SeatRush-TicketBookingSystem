package com.SeatRush.TicketBookingSystem.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "refreshToken")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private SeatRushUser seatRushUser;

    private String tokenHash;

    private LocalDateTime expireAt;

    private boolean isRevoked;

    public RefreshToken() {
    }

    public RefreshToken(Integer id, SeatRushUser seatRushUser, String tokenHash, LocalDateTime expireAt, boolean isRevoked) {
        this.id = id;
        this.seatRushUser = seatRushUser;
        this.tokenHash = tokenHash;
        this.expireAt = expireAt;
        this.isRevoked = isRevoked;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public SeatRushUser getSeatRushUser() {
        return seatRushUser;
    }

    public void setSeatRushUser(SeatRushUser seatRushUser) {
        this.seatRushUser = seatRushUser;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public void setTokenHash(String tokenHash) {
        this.tokenHash = tokenHash;
    }

    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(LocalDateTime expireAt) {
        this.expireAt = expireAt;
    }

    public boolean isRevoked() {
        return isRevoked;
    }

    public void setRevoked(boolean revoked) {
        isRevoked = revoked;
    }
}
