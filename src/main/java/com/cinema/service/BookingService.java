package com.cinema.service;

import com.cinema.entity.*;
import com.cinema.entity.enums.BookingStatus;
import com.cinema.entity.enums.PaymentMethod;
import com.cinema.entity.enums.PaymentStatus;
import com.cinema.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private ShowtimeRepository showtimeRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SeatRepository seatRepository;
    
    @Autowired
    private BookingSeatRepository bookingSeatRepository; // Ensure this repository is for BookingSeat, not Booking
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public Booking createBooking(Long userId, Long showtimeId, List<Long> seatIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        Showtime showtime = showtimeRepository.findById(showtimeId)
                .orElseThrow(() -> new RuntimeException("Showtime not found with id: " + showtimeId));
        
        // Check if showtime is in the future
        if (showtime.getStartTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot book for past showtime");
        }
        
        // Check seat availability
        for (Long seatId : seatIds) {
            Seat seat = seatRepository.findById(seatId)
                    .orElseThrow(() -> new RuntimeException("Seat not found with id: " + seatId));
            
            if (!seat.getIsAvailable()) {
                throw new RuntimeException("Seat " + seat.getRowChar() + seat.getSeatNumber() + " is not available");
            }
            
            // Check if seat belongs to the showtime's room
            if (!seat.getRoom().getId().equals(showtime.getRoom().getId())) {
                throw new RuntimeException("Seat does not belong to the showtime's room");
            }
        }
        
        // Calculate total price
        BigDecimal totalPrice = showtime.getPrice().multiply(BigDecimal.valueOf(seatIds.size()));
        
        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShowtime(showtime);
        booking.setTotalPrice(totalPrice);
        booking.setStatus(BookingStatus.PENDING);
        
        Booking savedBooking = bookingRepository.save(booking);
        
        // Create booking seats and mark seats as unavailable
        for (Long seatId : seatIds) {
            Seat seat = seatRepository.findById(seatId).get();
            
            BookingSeat bookingSeat = new BookingSeat();
            bookingSeat.setBooking(savedBooking);
            bookingSeat.setSeat(seat);
            bookingSeatRepository.save(bookingSeat);
            
            seat.setIsAvailable(false);
            seatRepository.save(seat);
        }
        
        return savedBooking;
    }
    
    public Booking confirmBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }
    
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        
        // Free up the seats
        for (BookingSeat bookingSeat : booking.getBookingSeats()) {
            Seat seat = bookingSeat.getSeat();
            seat.setIsAvailable(true);
            seatRepository.save(seat);
        }
        
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }
    
    public Payment processPayment(Long bookingId, PaymentMethod paymentMethod, String transactionId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        
        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(booking.getTotalPrice());
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus(PaymentStatus.COMPLETED);
        payment.setPaymentTime(LocalDateTime.now());
        payment.setTransactionId(transactionId);
        
        Payment savedPayment = paymentRepository.save(payment);
        
        // Confirm the booking
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);
        
        return savedPayment;
    }
    
    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public List<Booking> getBookingsByShowtime(Long showtimeId) {
        return bookingRepository.findByShowtimeId(showtimeId);
    }
    
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }
}