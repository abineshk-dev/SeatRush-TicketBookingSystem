package com.SeatRush.TicketBookingSystem.dto.response;

import java.time.LocalDate;
import java.util.List;

public class MovieResponseDto {

    private Integer id;
    private String title;
    private String description;
    private Integer duration;
    private String language;
    private LocalDate releaseDate;
    private String certification;
    private String posterUrl;
    private String status;
    private List<GenreResponseDto> genres;

    public MovieResponseDto() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getCertification() {
        return certification;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<GenreResponseDto> getGenres() {
        return genres;
    }

    public void setGenres(List<GenreResponseDto> genres) {
        this.genres = genres;
    }
}
