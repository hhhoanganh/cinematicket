package com.cinema.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ShowtimeDTO {
    
    public static class CreateRequest {
        @NotNull
        private Long movieId;
        
        @NotNull
        private Long roomId;
        
        @NotNull
        private LocalDateTime startTime;
        
        @NotNull
        private BigDecimal price;

        // Getters and Setters
        public Long getMovieId() { return movieId; }
        public void setMovieId(Long movieId) { this.movieId = movieId; }
        public Long getRoomId() { return roomId; }
        public void setRoomId(Long roomId) { this.roomId = roomId; }
        public LocalDateTime getStartTime() { return startTime; }
        public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
    }
    
    public static class Response {
        private Long id;
        private Long movieId;
        private String movieTitle;
        private Long roomId;
        private String roomName;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private BigDecimal price;
        private Integer availableSeats;
        
        public Response(com.cinema.entity.Showtime showtime, Integer availableSeats) {
            this.id = showtime.getId();
            this.movieId = showtime.getMovie().getId();
            this.movieTitle = showtime.getMovie().getTitle();
            this.roomId = showtime.getRoom().getId();
            this.roomName = showtime.getRoom().getName();
            this.startTime = showtime.getStartTime();
            this.endTime = showtime.getEndTime();
            this.price = showtime.getPrice();
            this.availableSeats = availableSeats;
        }

        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getMovieId() { return movieId; }
        public void setMovieId(Long movieId) { this.movieId = movieId; }
        public String getMovieTitle() { return movieTitle; }
        public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
        public Long getRoomId() { return roomId; }
        public void setRoomId(Long roomId) { this.roomId = roomId; }
        public String getRoomName() { return roomName; }
        public void setRoomName(String roomName) { this.roomName = roomName; }
        public LocalDateTime getStartTime() { return startTime; }
        public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
        public LocalDateTime getEndTime() { return endTime; }
        public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public Integer getAvailableSeats() { return availableSeats; }
        public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
    }
}