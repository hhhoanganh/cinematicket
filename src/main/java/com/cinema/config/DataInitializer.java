package com.cinema.config;

import com.cinema.entity.*;
import com.cinema.entity.enums.*;
import com.cinema.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private RoomRepository roomRepository;
    
    @Autowired
    private SeatRepository seatRepository;
    
    @Autowired
    private ShowtimeRepository showtimeRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize data if database is empty
        if (userRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@cinema.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setFullName("Administrator");
        admin.setRole(UserRole.ADMIN);
        userRepository.save(admin);
        
        // Create regular user
        User user = new User();
        user.setUsername("user");
        user.setEmail("user@cinema.com");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setFullName("Regular User");
        user.setRole(UserRole.CUSTOMER);
        userRepository.save(user);
        
        // Create movies
        Movie movie1 = new Movie();
        movie1.setTitle("Avengers: Endgame");
        movie1.setDescription("The epic conclusion to the Infinity Saga");
        movie1.setDuration(181);
        movie1.setGenre("Action, Adventure, Sci-Fi");
        movie1.setDirector("Anthony Russo, Joe Russo");
        movie1.setCast("Robert Downey Jr., Chris Evans, Mark Ruffalo");
        movie1.setReleaseDate(LocalDate.of(2019, 4, 26));
        movie1.setRating("PG-13");
        movie1.setStatus(MovieStatus.NOW_SHOWING);
        movieRepository.save(movie1);
        
        Movie movie2 = new Movie();
        movie2.setTitle("The Batman");
        movie2.setDescription("The Batman is a 2022 American superhero film based on the DC Comics character Batman");
        movie2.setDuration(176);
        movie2.setGenre("Action, Crime, Drama");
        movie2.setDirector("Matt Reeves");
        movie2.setCast("Robert Pattinson, Zoë Kravitz, Jeffrey Wright");
        movie2.setReleaseDate(LocalDate.of(2022, 3, 4));
        movie2.setRating("PG-13");
        movie2.setStatus(MovieStatus.NOW_SHOWING);
        movieRepository.save(movie2);
        
        // Create rooms
        Room room1 = new Room();
        room1.setName("Screen 1");
        room1.setCapacity(100);
        room1.setRoomType(RoomType.STANDARD);
        roomRepository.save(room1);
        
        Room room2 = new Room();
        room2.setName("Screen 2");
        room2.setCapacity(80);
        room2.setRoomType(RoomType.VIP);
        roomRepository.save(room2);
        
        // Create seats for room1
        for (char row = 'A'; row <= 'J'; row++) {
            for (int number = 1; number <= 10; number++) {
                Seat seat = new Seat();
                seat.setRoom(room1);
                seat.setRowChar(row);
                seat.setSeatNumber(number);
                seat.setSeatType(SeatType.NORMAL);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }
        }
        
        // Create seats for room2
        for (char row = 'A'; row <= 'H'; row++) {
            for (int number = 1; number <= 10; number++) {
                Seat seat = new Seat();
                seat.setRoom(room2);
                seat.setRowChar(row);
                seat.setSeatNumber(number);
                seat.setSeatType(row <= 'D' ? SeatType.VIP : SeatType.NORMAL);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }
        }
        
        // Create showtimes
        LocalDateTime now = LocalDateTime.now();
        
        Showtime showtime1 = new Showtime();
        showtime1.setMovie(movie1);
        showtime1.setRoom(room1);
        showtime1.setStartTime(now.plusHours(2));
        showtime1.setEndTime(now.plusHours(2).plusMinutes(movie1.getDuration() + 30));
        showtime1.setPrice(new BigDecimal("12.50"));
        showtimeRepository.save(showtime1);
        
        Showtime showtime2 = new Showtime();
        showtime2.setMovie(movie2);
        showtime2.setRoom(room2);
        showtime2.setStartTime(now.plusHours(4));
        showtime2.setEndTime(now.plusHours(4).plusMinutes(movie2.getDuration() + 30));
        showtime2.setPrice(new BigDecimal("15.00"));
        showtimeRepository.save(showtime2);
        
        System.out.println("Sample data initialized successfully!");
    }
}