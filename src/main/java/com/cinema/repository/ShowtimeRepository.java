package com.cinema.repository;

import com.cinema.entity.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    List<Showtime> findByMovieId(Long movieId);
    List<Showtime> findByRoomId(Long roomId);
    
    @Query("SELECT s FROM Showtime s WHERE s.startTime BETWEEN :start AND :end")
    List<Showtime> findShowtimesByDateRange(@Param("start") LocalDateTime start, 
                                           @Param("end") LocalDateTime end);
    
    @Query("SELECT s FROM Showtime s WHERE s.movie.id = :movieId AND s.startTime >= :startTime ORDER BY s.startTime ASC")
    List<Showtime> findUpcomingShowtimesByMovie(@Param("movieId") Long movieId, 
                                               @Param("startTime") LocalDateTime startTime);
    
    @Query("SELECT s FROM Showtime s WHERE s.room.id = :roomId AND " +
           "((s.startTime <= :endTime AND s.endTime >= :startTime))")
    List<Showtime> findConflictingShowtimes(@Param("roomId") Long roomId,
                                           @Param("startTime") LocalDateTime startTime,
                                           @Param("endTime") LocalDateTime endTime);
}