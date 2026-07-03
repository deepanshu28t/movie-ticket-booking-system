package com.example.movieticketbooking.catalog.infrastructure;

import com.example.movieticketbooking.catalog.domain.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}