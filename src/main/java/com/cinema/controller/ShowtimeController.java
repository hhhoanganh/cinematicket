package com.cinema.controller;

import com.cinema.dto.ShowtimeDTO;
import com.cinema.entity.Showtime;
import com.cinema.service.ShowtimeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/showtimes")
public class ShowtimeController {
    @Autowired
    private ShowtimeService showtimeService;
    
    @GetMapping
    public ResponseEntity<List<ShowtimeDTO.Response>> getAllShowtimes() {
        List<Showtime> showtimes = showtimeService.getAllShowtimes();
        List<ShowtimeDTO.Response> response = showtimes.stream()
                .map(st -> new ShowtimeDTO.Response(st, showtimeService.getAvailableSeats(st.getId())))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ShowtimeDTO.Response> getShowtimeById(@PathVariable Long id) {
        Showtime showtime = showtimeService.getShowtimeById(id)
                .orElseThrow(() -> new RuntimeException("Showtime not found with id: " + id));
        
        Integer availableSeats = showtimeService.getAvailableSeats(id);
        return ResponseEntity.ok(new ShowtimeDTO.Response(showtime, availableSeats));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowtimeDTO.Response> createShowtime(
            @Valid @RequestBody ShowtimeDTO.CreateRequest showtimeRequest) {
        Showtime showtime = new Showtime();
        // This will be set in service based on movieId and roomId
        Showtime createdShowtime = showtimeService.createShowtime(
            showtimeRequest.getMovieId(),
            showtimeRequest.getRoomId(),
            showtimeRequest.getStartTime(),
            showtimeRequest.getPrice()
        );
        
        Integer availableSeats = showtimeService.getAvailableSeats(createdShowtime.getId());
        return ResponseEntity.ok(new ShowtimeDTO.Response(createdShowtime, availableSeats));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowtimeDTO.Response> updateShowtime(
            @PathVariable Long id,
            @Valid @RequestBody ShowtimeDTO.CreateRequest showtimeRequest) {
        Showtime showtime = new Showtime();
        // This will be set in service
        Showtime updatedShowtime = showtimeService.updateShowtime(id, showtime);
        
        Integer availableSeats = showtimeService.getAvailableSeats(id);
        return ResponseEntity.ok(new ShowtimeDTO.Response(updatedShowtime, availableSeats));
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteShowtime(@PathVariable Long id) {
        showtimeService.deleteShowtime(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowtimeDTO.Response>> getShowtimesByMovie(@PathVariable Long movieId) {
        List<Showtime> showtimes = showtimeService.getShowtimesByMovie(movieId);
        List<ShowtimeDTO.Response> response = showtimes.stream()
                .map(st -> new ShowtimeDTO.Response(st, showtimeService.getAvailableSeats(st.getId())))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/upcoming/movie/{movieId}")
    public ResponseEntity<List<ShowtimeDTO.Response>> getUpcomingShowtimesByMovie(@PathVariable Long movieId) {
        List<Showtime> showtimes = showtimeService.getUpcomingShowtimesByMovie(movieId);
        List<ShowtimeDTO.Response> response = showtimes.stream()
                .map(st -> new ShowtimeDTO.Response(st, showtimeService.getAvailableSeats(st.getId())))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<ShowtimeDTO.Response>> getShowtimesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<Showtime> showtimes = showtimeService.getShowtimesByDateRange(start, end);
        List<ShowtimeDTO.Response> response = showtimes.stream()
                .map(st -> new ShowtimeDTO.Response(st, showtimeService.getAvailableSeats(st.getId())))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
}