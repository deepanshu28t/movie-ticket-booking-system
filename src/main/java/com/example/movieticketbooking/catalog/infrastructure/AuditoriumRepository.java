package com.example.movieticketbooking.catalog.infrastructure;

import com.example.movieticketbooking.catalog.domain.Auditorium;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditoriumRepository extends JpaRepository<Auditorium, Long> {}