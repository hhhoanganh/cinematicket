package com.cinema.dto;

import com.cinema.entity.enums.MovieStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class MovieDTO {
    
    public static class CreateRequest {
        @NotBlank
        private String title;
        
        private String description;
        
        @NotNull
        private Integer duration;
        
        private String genre;
        private String director;
        private String cast;
        private LocalDate releaseDate;
        private String rating;
        private String trailerUrl;
        private MovieStatus status;

        // Getters and Setters
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Integer getDuration() { return duration; }
        public void setDuration(Integer duration) { this.duration = duration; }
        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }
        public String getDirector() { return director; }
        public void setDirector(String director) { this.director = director; }
        public String getCast() { return cast; }
        public void setCast(String cast) { this.cast = cast; }
        public LocalDate getReleaseDate() { return releaseDate; }
        public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
        public String getRating() { return rating; }
        public void setRating(String rating) { this.rating = rating; }
        public String getTrailerUrl() { return trailerUrl; }
        public void setTrailerUrl(String trailerUrl) { this.trailerUrl = trailerUrl; }
        public MovieStatus getStatus() { return status; }
        public void setStatus(MovieStatus status) { this.status = status; }
    }
    
    public static class Response {
        private Long id;
        private String title;
        private String description;
        private Integer duration;
        private String genre;
        private String director;
        private String cast;
        private LocalDate releaseDate;
        private String rating;
        private String posterUrl;
        private String trailerUrl;
        private String status;
        
        public Response(com.cinema.entity.Movie movie) {
            this.id = movie.getId();
            this.title = movie.getTitle();
            this.description = movie.getDescription();
            this.duration = movie.getDuration();
            this.genre = movie.getGenre();
            this.director = movie.getDirector();
            this.cast = movie.getCast();
            this.releaseDate = movie.getReleaseDate();
            this.rating = movie.getRating();
            this.posterUrl = movie.getPosterUrl();
            this.trailerUrl = movie.getTrailerUrl();
            this.status = movie.getStatus().toString();
        }

        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Integer getDuration() { return duration; }
        public void setDuration(Integer duration) { this.duration = duration; }
        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }
        public String getDirector() { return director; }
        public void setDirector(String director) { this.director = director; }
        public String getCast() { return cast; }
        public void setCast(String cast) { this.cast = cast; }
        public LocalDate getReleaseDate() { return releaseDate; }
        public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
        public String getRating() { return rating; }
        public void setRating(String rating) { this.rating = rating; }
        public String getPosterUrl() { return posterUrl; }
        public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
        public String getTrailerUrl() { return trailerUrl; }
        public void setTrailerUrl(String trailerUrl) { this.trailerUrl = trailerUrl; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
    
    public static class UpdateRequest {
        private String title;
        private String description;
        private Integer duration;
        private String genre;
        private String director;
        private String cast;
        private LocalDate releaseDate;
        private String rating;
        private String trailerUrl;
        private MovieStatus status;

        // Getters and Setters
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Integer getDuration() { return duration; }
        public void setDuration(Integer duration) { this.duration = duration; }
        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }
        public String getDirector() { return director; }
        public void setDirector(String director) { this.director = director; }
        public String getCast() { return cast; }
        public void setCast(String cast) { this.cast = cast; }
        public LocalDate getReleaseDate() { return releaseDate; }
        public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
        public String getRating() { return rating; }
        public void setRating(String rating) { this.rating = rating; }
        public String getTrailerUrl() { return trailerUrl; }
        public void setTrailerUrl(String trailerUrl) { this.trailerUrl = trailerUrl; }
        public MovieStatus getStatus() { return status; }
        public void setStatus(MovieStatus status) { this.status = status; }
    }
}