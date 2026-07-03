package com.example.movieticketbooking.show.application;

import com.example.movieticketbooking.shared.error.ResourceNotFoundException;
import com.example.movieticketbooking.show.api.dto.ShowSeatResponse;
import com.example.movieticketbooking.show.api.dto.ShowSeatsResponse;
import com.example.movieticketbooking.show.infrastructure.ShowRepository;
import com.example.movieticketbooking.show.infrastructure.ShowSeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;

    public ShowService(
            ShowRepository showRepository,
            ShowSeatRepository showSeatRepository
    ) {
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
    }

    public ShowSeatsResponse getSeatsForShow(Long showId) {
        var show = showRepository.findById(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show not found with id: " + showId
                        )
                );

        List<ShowSeatResponse> seats = showSeatRepository.findByShowId(showId)
                .stream()
                .map(showSeat -> new ShowSeatResponse(
                        showSeat.getId(),
                        showSeat.getSeat().getRowLabel()
                                + showSeat.getSeat().getSeatNumber(),
                        showSeat.getSeat().getSeatType().name(),
                        showSeat.getStatus()
                ))
                .toList();

        return new ShowSeatsResponse(show.getId(), seats);
    }
}