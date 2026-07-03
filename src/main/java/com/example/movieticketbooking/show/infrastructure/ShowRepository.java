package com.example.movieticketbooking.show.infrastructure;

import com.example.movieticketbooking.show.domain.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show, Long> {
}