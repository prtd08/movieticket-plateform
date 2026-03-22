package com.movieticket.show_service.service;

import com.movieticket.show_service.entity.Theatre;
import com.movieticket.show_service.repository.TheatreRepository;
import com.movieticket.show_service.response.ScreenSummary;
import com.movieticket.show_service.response.TheatreResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class TheatreServiceImpl implements TheatreService{


    @Autowired
    private TheatreRepository theatreRepository;
    @Override
    public List<TheatreResponse> getTheatresByCity(String city) {
        return theatreRepository.getAvailableTheatres(city, Theatre.TheatreStatus.ACTIVE)
                .stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TheatreResponse getTheatreById(long theatreId) {
        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new RuntimeException("Theatre not found: " + theatreId));
        return toResponse(theatre);
    }

    private TheatreResponse toResponse(Theatre t) {
        List<ScreenSummary> screens = t.getScreens().stream()
                .map(s -> ScreenSummary.builder()
                        .id(s.getId())
                        .name(s.getName())
                        .totalCapacity(s.getTotalCapacity())
                        .supportedFormats(s.getSupportedFormats())
                        .build())
                .toList();

        return TheatreResponse.builder()
                .id(t.getId())
                .name(t.getName())
                .city(t.getCity().getName())
                .address(t.getAddress())
                .amenities(t.getAmenities())
                .status(t.getStatus().name())
                .screens(screens)
                .build();
    }
}
