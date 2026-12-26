        package com.SeatRush.TicketBookingSystem.model;

        import jakarta.persistence.*;
        import jakarta.validation.constraints.NotBlank;

        import java.time.LocalDate;
        import java.util.List;

        @Entity
        @Table(name = "movies")
        public class Movies {

            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Integer id;

            @NotBlank
            private String title;

            @NotBlank
            private String description;

            private Integer duration;

            @NotBlank
            private String language;

            private LocalDate releaseDate;

            @NotBlank
            private String certification;

            @NotBlank
            private String posterUrl;

            @NotBlank
            private String status;

            @ManyToMany
            @JoinTable(
                    name = "movie_genre",
                    joinColumns = @JoinColumn(name = "movie_id"),
                    inverseJoinColumns = @JoinColumn(name = "genre_id")
            )
            private List<Genre> genres;

            public Movies() {
            }

            public Movies(Integer id, String title, String description, Integer duration, String language, LocalDate releaseDate, String certification, String posterUrl, String status, List<Genre> genres) {
                this.id = id;
                this.title = title;
                this.description = description;
                this.duration = duration;
                this.language = language;
                this.releaseDate = releaseDate;
                this.certification = certification;
                this.posterUrl = posterUrl;
                this.status = status;
                this.genres = genres;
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

            public List<Genre> getGenres() {
                return genres;
            }

            public void setGenres(List<Genre> genres) {
                this.genres = genres;
            }
        }
