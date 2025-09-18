package com.cinema.service;

import com.cinema.entity.Movie;
import com.cinema.entity.Room;
import com.cinema.entity.Showtime;
import com.cinema.repository.BookingRepository;
import com.cinema.repository.MovieRepository;
import com.cinema.repository.RoomRepository;
import com.cinema.repository.ShowtimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ShowtimeService {
    @Autowired
    private ShowtimeRepository showtimeRepository;
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private RoomRepository roomRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    public List<Showtime> getAllShowtimes() {
        return showtimeRepository.findAll();
    }
    
    public Optional<Showtime> getShowtimeById(Long id) {
        return showtimeRepository.findById(id);
    }
    
    public Showtime createShowtime(Showtime showtime) {
        // Calculate end time based on movie duration
        Movie movie = showtime.getMovie();
        LocalDateTime startTime = showtime.getStartTime();
        LocalDateTime endTime = startTime.plusMinutes(movie.getDuration() + 30); // 30 minutes for cleaning
        
        // Check for conflicts
        List<Showtime> conflicts = showtimeRepository.findConflictingShowtimes(
            showtime.getRoom().getId(), startTime, endTime
        );
        
        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Showtime conflicts with existing showtime in the same room");
        }
        
        showtime.setEndTime(endTime);
        return showtimeRepository.save(showtime);
    }
    
    public Showtime createShowtime(Long movieId, Long roomId, LocalDateTime startTime, BigDecimal price) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + movieId));
        
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found with id: " + roomId));
        
        LocalDateTime endTime = startTime.plusMinutes(movie.getDuration() + 30);
        
        // Check for conflicts
        List<Showtime> conflicts = showtimeRepository.findConflictingShowtimes(roomId, startTime, endTime);
        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Showtime conflicts with existing showtime in the same room");
        }
        
        Showtime showtime = new Showtime();
        showtime.setMovie(movie);
        showtime.setRoom(room);
        showtime.setStartTime(startTime);
        showtime.setEndTime(endTime);
        showtime.setPrice(price);
        
        return showtimeRepository.save(showtime);
    }
    
    public Showtime updateShowtime(Long id, Showtime showtimeDetails) {
        return showtimeRepository.findById(id).map(showtime -> {
            showtime.setStartTime(showtimeDetails.getStartTime());
            showtime.setEndTime(showtimeDetails.getEndTime());
            showtime.setPrice(showtimeDetails.getPrice());
            return showtimeRepository.save(showtime);
        }).orElseThrow(() -> new RuntimeException("Showtime not found with id: " + id));
    }
    
    public void deleteShowtime(Long id) {
        showtimeRepository.deleteById(id);
    }
    
    public List<Showtime> getShowtimesByMovie(Long movieId) {
        return showtimeRepository.findByMovieId(movieId);
    }
    
    public List<Showtime> getShowtimesByRoom(Long roomId) {
        return showtimeRepository.findByRoomId(roomId);
    }
    
    public List<Showtime> getShowtimesByDateRange(LocalDateTime start, LocalDateTime end) {
        return showtimeRepository.findShowtimesByDateRange(start, end);
    }
    
    public List<Showtime> getUpcomingShowtimesByMovie(Long movieId) {
        return showtimeRepository.findUpcomingShowtimesByMovie(movieId, LocalDateTime.now());
    }
    
    public Integer getAvailableSeats(Long showtimeId) {
        Showtime showtime = showtimeRepository.findById(showtimeId)
                .orElseThrow(() -> new RuntimeException("Showtime not found"));
        
        int totalSeats = showtime.getRoom().getCapacity();
        int bookedSeats = bookingRepository.countBookedSeatsByShowtime(showtimeId);
        
        return totalSeats - bookedSeats;
    }
}