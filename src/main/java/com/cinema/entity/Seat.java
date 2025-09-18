package com.cinema.entity;

import com.cinema.entity.enums.SeatType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "seats")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;

    @NotNull
    @Column(name = "row_char")
    private Character rowChar;

    @NotNull
    @Column(name = "seat_number")
    private Integer seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat_type")
    private SeatType seatType = SeatType.NORMAL;

    @Column(name = "is_available")
    private Boolean isAvailable = true;

    // Constructors
    public Seat() {}

    public Seat(Room room, Character rowChar, Integer seatNumber, SeatType seatType) {
        this.room = room;
        this.rowChar = rowChar;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }

    public Character getRowChar() { return rowChar; }
    public void setRowChar(Character rowChar) { this.rowChar = rowChar; }

    public Integer getSeatNumber() { return seatNumber; }
    public void setSeatNumber(Integer seatNumber) { this.seatNumber = seatNumber; }

    public SeatType getSeatType() { return seatType; }
    public void setSeatType(SeatType seatType) { this.seatType = seatType; }

    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }
}