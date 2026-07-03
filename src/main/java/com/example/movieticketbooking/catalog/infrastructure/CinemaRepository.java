package com.example.movieticketbooking.catalog.infrastructure;

import com.example.movieticketbooking.catalog.domain.Cinema;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {}