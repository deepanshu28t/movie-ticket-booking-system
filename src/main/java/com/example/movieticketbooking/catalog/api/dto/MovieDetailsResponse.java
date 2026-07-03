package com.example.movieticketbooking.catalog.api.dto;

import java.time.LocalDate;

public record MovieDetailsResponse(
        Long id,
        String title,
        String language,
        Integer durationMinutes,
        String genre,
        LocalDate releaseDate
) {}