package com.example.movieticketbooking.show.api.dto;

import com.example.movieticketbooking.show.domain.ShowSeatStatus;

public record ShowSeatResponse(
        Long showSeatId,
        String label,
        String seatType,
        ShowSeatStatus status
) {
}