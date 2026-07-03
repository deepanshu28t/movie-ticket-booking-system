package com.example.movieticketbooking.catalog.infrastructure;

import com.example.movieticketbooking.catalog.domain.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {}