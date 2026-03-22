package com.movieticket.show_service.controller;


import com.movieticket.show_service.request.CreateShowRequest;
import com.movieticket.show_service.request.UpdateShowRequest;
import com.movieticket.show_service.response.ShowResponse;
import com.movieticket.show_service.response.TheatreResponse;
import com.movieticket.show_service.service.ShowService;
import com.movieticket.show_service.service.TheatreService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("api/v1")
@Slf4j
public class TheatreController {


    @Autowired
    private TheatreService theatreService;

    @Autowired
    private ShowService showService;

    /**
     * GET /api/v1/theatres?city=
     * List theatres in a city.
     */
    @GetMapping("/theatres")
    public ResponseEntity<List<TheatreResponse>> getTheatres(@RequestParam String city) {
        List<TheatreResponse> theatres =theatreService.getTheatresByCity(city);
        return ResponseEntity.ok(theatres);
    }

    /**
     * GET /api/v1/theatres/{theatreId}
     */
    @GetMapping("/theatres/{theatreId}")
    public ResponseEntity<TheatreResponse> getTheatre(@PathVariable long theatreId) {
        return ResponseEntity.ok(theatreService.getTheatreById(theatreId));
    }
// ── Theatre Partner endpoints (ROLE_THEATRE_MANAGER) ───────────────────

    /**
     * POST /api/v1/theatres/{theatreId}/shows
     * Theatre creates a new show.
     */
    @PostMapping("/theatres/{theatreId}/shows")
    @PreAuthorize("hasRole('THEATRE_MANAGER')")
    public ResponseEntity<ShowResponse> createShow(
            @PathVariable long theatreId,
            @Valid @RequestBody CreateShowRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(showService.createShow(theatreId, request));
    }

    /**
     * PUT /api/v1/theatres/{theatreId}/shows/{showId}
     * Update a show.
     */
    @PutMapping("/theatres/{theatreId}/shows/{showId}")
    @PreAuthorize("hasRole('THEATRE_MANAGER')")
    public ResponseEntity<ShowResponse> updateShow(
            @PathVariable long theatreId,
            @PathVariable long showId,
            @Valid @RequestBody UpdateShowRequest request
    ) {
        return ResponseEntity.ok(showService.updateShow(theatreId, showId, request));
    }

    /**
     * DELETE /api/v1/theatres/{theatreId}/shows/{showId}
     * Cancel a show.
     */
    @DeleteMapping("/theatres/{theatreId}/shows/{showId}")
    @PreAuthorize("hasRole('THEATRE_MANAGER')")
    public ResponseEntity<Void> cancelShow(
            @PathVariable long theatreId,
            @PathVariable long showId
    ) {
        showService.cancelShow(theatreId, showId);
        return ResponseEntity.noContent().build();
    }



}
