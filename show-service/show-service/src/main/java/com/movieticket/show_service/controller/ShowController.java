package com.movieticket.show_service.controller;

import com.movieticket.show_service.entity.Show;
import com.movieticket.show_service.entity.Theatre;
import com.movieticket.show_service.response.ShowResponse;
import com.movieticket.show_service.response.TheatreResponse;
import com.movieticket.show_service.service.ShowService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1")
@Slf4j
public class ShowController {



    @Autowired
    private  ShowService showService;



    /**
     * GET /api/v1/shows?movieId=&city=&date=
     * Browse shows for a movie in a city on a date.
     */
    @GetMapping(value ="/shows", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ShowResponse>> getShows(
            @RequestParam String movieId,
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        log.info("Request here"+movieId +" "+city+ " "+date);
        return ResponseEntity.ok(showService.getShowsByMovieCityDate(movieId, city, date));
    }







}
