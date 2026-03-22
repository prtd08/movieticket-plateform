package com.movieticket.show_service.service;

import com.movieticket.show_service.entity.*;
import com.movieticket.show_service.repository.ShowRepository;
import com.movieticket.show_service.repository.TheatreRepository;
import com.movieticket.show_service.request.CreateShowRequest;
import com.movieticket.show_service.request.SeatCategoryRequest;
import com.movieticket.show_service.request.UpdateShowRequest;
import com.movieticket.show_service.response.ShowResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
@Slf4j
public class ShowServiceImpl implements ShowService {


    @Autowired
    private ShowRepository showRepository;

    @Autowired
     private TheatreRepository theatreRepository;



    @Override
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByMovieCityDate(String movieId, String city, LocalDate date) {

        log.info("Request is in service");
        log.info("movieId = [{}], length = {}", movieId, movieId.length());

        List<Show> data = showRepository.getAvailableShows(movieId,city,date, Show.ShowStatus.SCHEDULED);
        log.info("Data is " +data.size());
        return data.stream()
                .map(this::toShowResponse)
                .toList();
    }

    @Override
    @Transactional
    public ShowResponse createShow(long theatreId, CreateShowRequest request) {
        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new RuntimeException("Theatre not found: " + theatreId));

        Screen screen = theatre.getScreens().stream()
                .filter(s -> s.getId().equals(request.getScreenId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Screen not found: " + request.getScreenId()));

        Show show = Show.builder()
                .movieId(request.getMovieId())
                .theatre(theatre)
                .screen(screen)
                .basePrice(request.getBasePrice())
                .showDate(request.getShowDate())
                .showTime(request.getShowTime())
                .language(request.getLanguage())
                .format(request.getFormat())
                .city(theatre.getCity())
                .status(Show.ShowStatus.SCHEDULED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Generate seat inventory from categories
        List<SeatInventory> seats = new ArrayList<>();
        char row = 'A';
        for (SeatCategoryRequest cat : request.getSeatCategories()) {
            for (int i = 1; i <= cat.getTotalSeats(); i++) {
                String seatId = String.valueOf(row) + i;
                seats.add(SeatInventory.builder()
                        .show(show)
                        .seatId(seatId)
                        .category(cat.getCategory())
                        .price(cat.getPrice())
                        .status(SeatInventory.SeatStatus.AVAILABLE)
                        .build());
            }
            row++;
        }
        show.getSeatInventories().addAll(seats);

        Show saved = showRepository.save(show);
        log.info("Show created: id={}, movie={}, theatre={}, date={} {}",
                saved.getId(), request.getMovieId(), theatreId, request.getShowDate(), request.getShowTime());
        return toShowResponse(saved);
    }

    @Override
    public ShowResponse updateShow(long theatreId, long showId, UpdateShowRequest request) {
        Show show = showRepository.findByIdAndTheatreId(showId, theatreId)
                .orElseThrow(() -> new RuntimeException("Show not found: " + showId));

        if (request.getShowTime() != null) show.setShowTime(request.getShowTime());
        if (request.getStatus() != null) show.setStatus(Show.ShowStatus.valueOf(request.getStatus()));
        show.setUpdatedAt(LocalDateTime.now());

        return toShowResponse(showRepository.save(show));
    }

    @Override
    public void cancelShow(long theatreId, long showId) {
        Show show = showRepository.findByIdAndTheatreId(showId, theatreId)
                .orElseThrow(() -> new RuntimeException("Show not found: " + showId));
        show.setStatus(Show.ShowStatus.CANCELLED);
        showRepository.save(show);
        log.info("Show cancelled: id={}", showId);
    }


    private ShowResponse toShowResponse(Show show) {

        log.info("here is the code");
        log.info(String.valueOf(show));
        long available = show.getSeatInventories().stream()
                .filter(s -> s.getStatus() == SeatInventory.SeatStatus.AVAILABLE).count();

        Map<SeatInventory.SeatCategory, BigDecimal> priceMatrix = show.getSeatInventories().stream()
                .collect(Collectors.toMap(
                        SeatInventory::getCategory,
                        SeatInventory::getPrice,
                        (a, b) -> a
                ));

        return ShowResponse.builder()
                .showId(show.getId())
                .movieId(show.getMovieId())
                .theatreId(show.getTheatre().getId())
                .theatreName(show.getTheatre().getName())
                .city(show.getCity().getName())
                .showDate(show.getShowDate())
                .showTime(show.getShowTime())
                .language(show.getLanguage())
                .format(show.getFormat())
                .status(show.getStatus().name())
                .totalSeats(show.getSeatInventories().size())
                .availableSeats((int) available)
                .priceMatrix(priceMatrix)
                .build();
    }

}
