package com.cinema.service;

import com.cinema.entity.Movie;
import com.cinema.entity.enums.MovieStatus;
import com.cinema.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private ImageStorageService imageStorageService;
    
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
    
    public Page<Movie> getMovies(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }
    
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }
    
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }
    
    public Movie createMovieWithPoster(Movie movie, MultipartFile posterFile) throws IOException {
        if (posterFile != null && !posterFile.isEmpty()) {
            String imagePath = imageStorageService.storeImage(posterFile, "posters");
            movie.setPosterUrl(imagePath);
        }
        return movieRepository.save(movie);
    }
    
    public Movie updateMovie(Long id, Movie movieDetails) {
        return movieRepository.findById(id).map(movie -> {
            movie.setTitle(movieDetails.getTitle());
            movie.setDescription(movieDetails.getDescription());
            movie.setDuration(movieDetails.getDuration());
            movie.setGenre(movieDetails.getGenre());
            movie.setDirector(movieDetails.getDirector());
            movie.setCast(movieDetails.getCast());
            movie.setReleaseDate(movieDetails.getReleaseDate());
            movie.setRating(movieDetails.getRating());
            movie.setTrailerUrl(movieDetails.getTrailerUrl());
            movie.setStatus(movieDetails.getStatus());
            return movieRepository.save(movie);
        }).orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }
    
    public Movie updateMoviePoster(Long id, MultipartFile posterFile) throws IOException {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        // Delete old poster if exists
        if (movie.getPosterUrl() != null) {
            imageStorageService.deleteImage(movie.getPosterUrl());
        }
        
        // Store new poster
        String imagePath = imageStorageService.storeImage(posterFile, "posters");
        movie.setPosterUrl(imagePath);
        
        return movieRepository.save(movie);
    }
    
    public void deleteMovie(Long id) throws IOException {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        // Delete poster if exists
        if (movie.getPosterUrl() != null) {
            imageStorageService.deleteImage(movie.getPosterUrl());
        }
        
        movieRepository.deleteById(id);
    }
    
    public List<Movie> getMoviesByStatus(MovieStatus status) {
        return movieRepository.findByStatus(status);
    }
    
    public List<Movie> searchMovies(String keyword) {
        return movieRepository.searchMovies(keyword);
    }
    
    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenreContaining(genre);
    }
    
    public List<Movie> getMoviesByReleaseDateRange(LocalDate startDate, LocalDate endDate) {
        return movieRepository.findMoviesByReleaseDateRange(startDate, endDate);
    }
}