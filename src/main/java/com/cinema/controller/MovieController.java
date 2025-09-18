package com.cinema.controller;

import com.cinema.dto.MovieDTO;
import com.cinema.entity.Movie;
import com.cinema.entity.enums.MovieStatus;
import com.cinema.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    
    @GetMapping
    public ResponseEntity<List<MovieDTO.Response>> getAllMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Movie> movies = movieService.getMovies(pageable);
        
        List<MovieDTO.Response> response = movies.getContent().stream()
                .map(MovieDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MovieDTO.Response> getMovieById(@PathVariable Long id) {
        Movie movie = movieService.getMovieById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        return ResponseEntity.ok(new MovieDTO.Response(movie));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieDTO.Response> createMovie(
            @Valid @RequestBody MovieDTO.CreateRequest movieRequest) {
        Movie movie = new Movie();
        movie.setTitle(movieRequest.getTitle());
        movie.setDescription(movieRequest.getDescription());
        movie.setDuration(movieRequest.getDuration());
        movie.setGenre(movieRequest.getGenre());
        movie.setDirector(movieRequest.getDirector());
        movie.setCast(movieRequest.getCast());
        movie.setReleaseDate(movieRequest.getReleaseDate());
        movie.setRating(movieRequest.getRating());
        movie.setTrailerUrl(movieRequest.getTrailerUrl());
        movie.setStatus(movieRequest.getStatus());
        
        Movie createdMovie = movieService.createMovie(movie);
        return ResponseEntity.ok(new MovieDTO.Response(createdMovie));
    }
    
    @PostMapping("/with-poster")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieDTO.Response> createMovieWithPoster(
            @RequestPart("movie") @Valid MovieDTO.CreateRequest movieRequest,
            @RequestPart(value = "poster", required = false) MultipartFile posterFile) throws IOException {
        Movie movie = new Movie();
        movie.setTitle(movieRequest.getTitle());
        movie.setDescription(movieRequest.getDescription());
        movie.setDuration(movieRequest.getDuration());
        movie.setGenre(movieRequest.getGenre());
        movie.setDirector(movieRequest.getDirector());
        movie.setCast(movieRequest.getCast());
        movie.setReleaseDate(movieRequest.getReleaseDate());
        movie.setRating(movieRequest.getRating());
        movie.setTrailerUrl(movieRequest.getTrailerUrl());
        movie.setStatus(movieRequest.getStatus());
        
        Movie createdMovie = movieService.createMovieWithPoster(movie, posterFile);
        return ResponseEntity.ok(new MovieDTO.Response(createdMovie));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieDTO.Response> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieDTO.UpdateRequest movieRequest) {
        Movie movie = new Movie();
        movie.setTitle(movieRequest.getTitle());
        movie.setDescription(movieRequest.getDescription());
        movie.setDuration(movieRequest.getDuration());
        movie.setGenre(movieRequest.getGenre());
        movie.setDirector(movieRequest.getDirector());
        movie.setCast(movieRequest.getCast());
        movie.setReleaseDate(movieRequest.getReleaseDate());
        movie.setRating(movieRequest.getRating());
        movie.setTrailerUrl(movieRequest.getTrailerUrl());
        movie.setStatus(movieRequest.getStatus());
        
        Movie updatedMovie = movieService.updateMovie(id, movie);
        return ResponseEntity.ok(new MovieDTO.Response(updatedMovie));
    }
    
    @PostMapping("/{id}/upload-poster")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieDTO.Response> uploadMoviePoster(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {
        Movie updatedMovie = movieService.updateMoviePoster(id, file);
        return ResponseEntity.ok(new MovieDTO.Response(updatedMovie));
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) throws IOException {
        movieService.deleteMovie(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<MovieDTO.Response>> getMoviesByStatus(@PathVariable MovieStatus status) {
        List<Movie> movies = movieService.getMoviesByStatus(status);
        List<MovieDTO.Response> response = movies.stream()
                .map(MovieDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<MovieDTO.Response>> searchMovies(@RequestParam String keyword) {
        List<Movie> movies = movieService.searchMovies(keyword);
        List<MovieDTO.Response> response = movies.stream()
                .map(MovieDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<MovieDTO.Response>> getMoviesByGenre(@PathVariable String genre) {
        List<Movie> movies = movieService.getMoviesByGenre(genre);
        List<MovieDTO.Response> response = movies.stream()
                .map(MovieDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/release-date")
    public ResponseEntity<List<MovieDTO.Response>> getMoviesByReleaseDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        List<Movie> movies = movieService.getMoviesByReleaseDateRange(startDate, endDate);
        List<MovieDTO.Response> response = movies.stream()
                .map(MovieDTO.Response::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
}