package com.example.movieticketbooking.show.api;

import com.example.movieticketbooking.show.api.dto.ShowSeatsResponse;
import com.example.movieticketbooking.show.application.ShowService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @GetMapping("/{showId}/seats")
    public ShowSeatsResponse getSeats(
            @PathVariable Long showId
    ) {
        return showService.getSeatsForShow(showId);
    }
}