package com.example.movieticketbooking.catalog.application;

import com.example.movieticketbooking.catalog.api.dto.CityResponse;
import com.example.movieticketbooking.catalog.api.dto.MovieDetailsResponse;
import com.example.movieticketbooking.catalog.api.dto.MovieResponse;
import com.example.movieticketbooking.catalog.infrastructure.CityRepository;
import com.example.movieticketbooking.catalog.infrastructure.MovieRepository;
import com.example.movieticketbooking.shared.error.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    private final CityRepository cityRepository;
    private final MovieRepository movieRepository;

    public CatalogService(
            CityRepository cityRepository,
            MovieRepository movieRepository
    ) {
        this.cityRepository = cityRepository;
        this.movieRepository = movieRepository;
    }

    public MovieDetailsResponse getMovieById(Long movieId) {
        var movie = movieRepository.findById(movieId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: " + movieId
                        )
                );

        return new MovieDetailsResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getLanguage(),
                movie.getDurationMinutes(),
                movie.getGenre(),
                movie.getReleaseDate()
        );
    }

    public List<CityResponse> getAllCities() {
        return cityRepository.findAll()
                .stream()
                .map(city -> new CityResponse(
                        city.getId(),
                        city.getName(),
                        city.getState()
                ))
                .toList();
    }

    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getTitle(),
                        movie.getGenre(),
                        movie.getLanguage()
                ))
                .toList();
    }

}