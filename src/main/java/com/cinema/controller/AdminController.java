package com.cinema.controller;

import com.cinema.entity.Booking;
import com.cinema.entity.Movie;
import com.cinema.entity.Showtime;
import com.cinema.entity.User;
import com.cinema.entity.enums.BookingStatus;
import com.cinema.entity.enums.MovieStatus;
import com.cinema.service.BookingService;
import com.cinema.service.MovieService;
import com.cinema.service.ShowtimeService;
import com.cinema.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private ShowtimeService showtimeService;
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private UserService userService;
    
    // Dashboard statistics
    @GetMapping("/dashboard/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        // This would typically call a dedicated service for dashboard statistics
        // For now, we'll return some mock data structure
        return ResponseEntity.ok(Map.of(
            "totalMovies", movieService.getAllMovies().size(),
            "totalUsers", userService.getAllUsers().size(),
            "totalBookings", bookingService.getAllBookings().size(),
            "revenue", calculateTotalRevenue()
        ));
    }
    
    // Movie management endpoints that might need additional admin functionality
    @PostMapping("/movies/{id}/status")
    public ResponseEntity<Movie> updateMovieStatus(
            @PathVariable Long id,
            @RequestParam MovieStatus status) {
        Movie movie = movieService.getMovieById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        
        movie.setStatus(status);
        Movie updatedMovie = movieService.updateMovie(id, movie);
        return ResponseEntity.ok(updatedMovie);
    }
    
    // Showtime management
    @GetMapping("/showtimes/conflicts")
    public ResponseEntity<List<Showtime>> checkShowtimeConflicts(
            @RequestParam Long roomId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        // This would check for conflicts - implementation would be in service
        return ResponseEntity.ok().build();
    }
    
    // Booking management
    @GetMapping("/bookings/status/{status}")
    public ResponseEntity<List<Booking>> getBookingsByStatus(@PathVariable BookingStatus status) {
        List<Booking> bookings = bookingService.getBookingsByStatus(status);
        return ResponseEntity.ok(bookings);
    }
    
    @PostMapping("/bookings/{id}/force-cancel")
    public ResponseEntity<Booking> forceCancelBooking(@PathVariable Long id) {
        Booking booking = bookingService.cancelBooking(id);
        return ResponseEntity.ok(booking);
    }
    
    // Reporting endpoints
    @GetMapping("/reports/revenue")
    public ResponseEntity<Map<String, Object>> getRevenueReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        // Implementation would generate revenue report
        return ResponseEntity.ok(Map.of(
            "period", startDate + " to " + endDate,
            "totalRevenue", 0,
            "bookingCount", 0
        ));
    }
    
    private Double calculateTotalRevenue() {
        // Simple implementation - in real app, this would query the database
        return bookingService.getAllBookings().stream()
                .filter(booking -> booking.getStatus() == BookingStatus.CONFIRMED)
                .mapToDouble(booking -> booking.getTotalPrice().doubleValue())
                .sum();
    }
}