package com.example.movieticketbooking.catalog.api.dto;

public record MovieResponse(
        Long id,
        String title,
        String language,
        String genre
) {}
