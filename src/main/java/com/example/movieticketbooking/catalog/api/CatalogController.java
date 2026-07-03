package com.example.movieticketbooking.catalog.api;

import com.example.movieticketbooking.catalog.api.dto.CityResponse;
import com.example.movieticketbooking.catalog.api.dto.MovieDetailsResponse;
import com.example.movieticketbooking.catalog.api.dto.MovieResponse;
import com.example.movieticketbooking.catalog.application.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/api/v1/cities")
    public List<CityResponse> getCities() {
        return catalogService.getAllCities();
    }

    @GetMapping("/api/v1/movies")
    public List<MovieResponse> getMovies() {
        return catalogService.getAllMovies();
    }

    @GetMapping("/api/v1/movies/{movieId}")
    public MovieDetailsResponse getMovieById(
            @PathVariable Long movieId
    ) {
        return catalogService.getMovieById(movieId);
    }


}