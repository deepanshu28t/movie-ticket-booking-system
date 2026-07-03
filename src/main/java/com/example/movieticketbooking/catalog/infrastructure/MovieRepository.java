package com.example.movieticketbooking.catalog.infrastructure;

import com.example.movieticketbooking.catalog.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}