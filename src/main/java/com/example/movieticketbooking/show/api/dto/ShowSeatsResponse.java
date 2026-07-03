package com.example.movieticketbooking.show.api.dto;

import java.util.List;

public record ShowSeatsResponse(
        Long showId,
        List<ShowSeatResponse> seats
) {
}