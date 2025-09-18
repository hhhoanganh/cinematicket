package com.cinema.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class BookingDTO {
    
    public static class CreateRequest {
        @NotNull
        private Long showtimeId;
        
        @NotNull
        private List<Long> seatIds;

        // Getters and Setters
        public Long getShowtimeId() { return showtimeId; }
        public void setShowtimeId(Long showtimeId) { this.showtimeId = showtimeId; }
        public List<Long> getSeatIds() { return seatIds; }
        public void setSeatIds(List<Long> seatIds) { this.seatIds = seatIds; }
    }
    
    public static class Response {
        private Long id;
        private Long userId;
        private String userName;
        private Long showtimeId;
        private String movieTitle;
        private LocalDateTime showtime;
        private String roomName;
        private List<SeatInfo> seats;
        private BigDecimal totalPrice;
        private String status;
        private LocalDateTime bookingTime;
        private PaymentInfo payment;
        
        // Constructor, Getters and Setters
        public Response(com.cinema.entity.Booking booking) {
            this.id = booking.getId();
            this.userId = booking.getUser().getId();
            this.userName = booking.getUser().getFullName();
            this.showtimeId = booking.getShowtime().getId();
            this.movieTitle = booking.getShowtime().getMovie().getTitle();
            this.showtime = booking.getShowtime().getStartTime();
            this.roomName = booking.getShowtime().getRoom().getName();
            this.totalPrice = booking.getTotalPrice();
            this.status = booking.getStatus().toString();
            this.bookingTime = booking.getBookingTime();
            
            this.seats = booking.getBookingSeats().stream()
                .map(bs -> new SeatInfo(bs.getSeat()))
                .collect(Collectors.toList());
            
            if (booking.getPayment() != null) {
                this.payment = new PaymentInfo(booking.getPayment());
            }
        }
        
        public static class SeatInfo {
            private Long id;
            private String rowChar;
            private Integer seatNumber;
            private String seatType;
            
            public SeatInfo(com.cinema.entity.Seat seat) {
                this.id = seat.getId();
                this.rowChar = seat.getRowChar().toString();
                this.seatNumber = seat.getSeatNumber();
                this.seatType = seat.getSeatType().toString();
            }
            
            // Getters and Setters
            public Long getId() { return id; }
            public void setId(Long id) { this.id = id; }
            public String getRowChar() { return rowChar; }
            public void setRowChar(String rowChar) { this.rowChar = rowChar; }
            public Integer getSeatNumber() { return seatNumber; }
            public void setSeatNumber(Integer seatNumber) { this.seatNumber = seatNumber; }
            public String getSeatType() { return seatType; }
            public void setSeatType(String seatType) { this.seatType = seatType; }
        }
        
        public static class PaymentInfo {
            private Long id;
            private BigDecimal amount;
            private String paymentMethod;
            private String paymentStatus;
            private LocalDateTime paymentTime;
            private String transactionId;
            
            public PaymentInfo(com.cinema.entity.Payment payment) {
                this.id = payment.getId();
                this.amount = payment.getAmount();
                this.paymentMethod = payment.getPaymentMethod().toString();
                this.paymentStatus = payment.getPaymentStatus().toString();
                this.paymentTime = payment.getPaymentTime();
                this.transactionId = payment.getTransactionId();
            }
            
            // Getters and Setters
            public Long getId() { return id; }
            public void setId(Long id) { this.id = id; }
            public BigDecimal getAmount() { return amount; }
            public void setAmount(BigDecimal amount) { this.amount = amount; }
            public String getPaymentMethod() { return paymentMethod; }
            public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
            public String getPaymentStatus() { return paymentStatus; }
            public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
            public LocalDateTime getPaymentTime() { return paymentTime; }
            public void setPaymentTime(LocalDateTime paymentTime) { this.paymentTime = paymentTime; }
            public String getTransactionId() { return transactionId; }
            public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
        }

        // Getters and Setters for Response class
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }
        public Long getShowtimeId() { return showtimeId; }
        public void setShowtimeId(Long showtimeId) { this.showtimeId = showtimeId; }
        public String getMovieTitle() { return movieTitle; }
        public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
        public LocalDateTime getShowtime() { return showtime; }
        public void setShowtime(LocalDateTime showtime) { this.showtime = showtime; }
        public String getRoomName() { return roomName; }
        public void setRoomName(String roomName) { this.roomName = roomName; }
        public List<SeatInfo> getSeats() { return seats; }
        public void setSeats(List<SeatInfo> seats) { this.seats = seats; }
        public BigDecimal getTotalPrice() { return totalPrice; }
        public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public LocalDateTime getBookingTime() { return bookingTime; }
        public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
        public PaymentInfo getPayment() { return payment; }
        public void setPayment(PaymentInfo payment) { this.payment = payment; }
    }
}