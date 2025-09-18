package com.cinema.repository;

import com.cinema.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByRoomId(Long roomId);
    List<Seat> findByRoomIdAndIsAvailable(Long roomId, Boolean isAvailable);
    
    @Query("SELECT s FROM Seat s WHERE s.room.id = :roomId AND s.rowChar = :rowChar AND s.seatNumber = :seatNumber")
    Optional<Seat> findByRoomAndPosition(@Param("roomId") Long roomId, 
                                        @Param("rowChar") Character rowChar, 
                                        @Param("seatNumber") Integer seatNumber);
    
    @Query("SELECT s FROM Seat s WHERE s.room.id = :roomId AND s.isAvailable = true")
    List<Seat> findAvailableSeatsByRoom(@Param("roomId") Long roomId);
}