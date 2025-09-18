package com.cinema.controller;

import com.cinema.dto.BookingDTO;
import com.cinema.entity.Booking;
import com.cinema.entity.enums.PaymentMethod;
import com.cinema.security.UserPrincipal;
import com.cinema.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired
    private BookingService bookingService;
    
    @GetMapping
    public ResponseEntity<List<BookingDTO.Response>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        List<BookingDTO.Response> response = bookings.stream()
                .map(BookingDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BookingDTO.Response> getBookingById(@PathVariable Long id) {
        Booking booking = bookingService.getBookingById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        return ResponseEntity.ok(new BookingDTO.Response(booking));
    }
    
    @PostMapping
    public ResponseEntity<BookingDTO.Response> createBooking(
            @Valid @RequestBody BookingDTO.CreateRequest bookingRequest,
            Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        Long userId = userPrincipal.getId();
        
        Booking booking = bookingService.createBooking(
            userId,
            bookingRequest.getShowtimeId(),
            bookingRequest.getSeatIds()
        );
        
        return ResponseEntity.ok(new BookingDTO.Response(booking));
    }
    
    @PostMapping("/{id}/confirm")
    public ResponseEntity<BookingDTO.Response> confirmBooking(@PathVariable Long id) {
        Booking booking = bookingService.confirmBooking(id);
        return ResponseEntity.ok(new BookingDTO.Response(booking));
    }
    
    @PostMapping("/{id}/cancel")
    public ResponseEntity<BookingDTO.Response> cancelBooking(@PathVariable Long id) {
        Booking booking = bookingService.cancelBooking(id);
        return ResponseEntity.ok(new BookingDTO.Response(booking));
    }
    
    @PostMapping("/{id}/payment")
    public ResponseEntity<?> processPayment(
            @PathVariable Long id,
            @RequestParam PaymentMethod paymentMethod,
            @RequestParam(required = false) String transactionId) {
        bookingService.processPayment(id, paymentMethod, transactionId);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingDTO.Response>> getBookingsByUser(@PathVariable Long userId) {
        List<Booking> bookings = bookingService.getBookingsByUser(userId);
        List<BookingDTO.Response> response = bookings.stream()
                .map(BookingDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingDTO.Response>> getMyBookings(Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        Long userId = userPrincipal.getId();
        
        List<Booking> bookings = bookingService.getBookingsByUser(userId);
        List<BookingDTO.Response> response = bookings.stream()
                .map(BookingDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/showtime/{showtimeId}")
    public ResponseEntity<List<BookingDTO.Response>> getBookingsByShowtime(@PathVariable Long showtimeId) {
        List<Booking> bookings = bookingService.getBookingsByShowtime(showtimeId);
        List<BookingDTO.Response> response = bookings.stream()
                .map(BookingDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
}