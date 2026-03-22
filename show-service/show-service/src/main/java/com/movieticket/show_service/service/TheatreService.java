package com.movieticket.show_service.service;

import com.movieticket.show_service.entity.Theatre;
import com.movieticket.show_service.response.TheatreResponse;

import java.util.List;

public interface TheatreService {


    List<TheatreResponse> getTheatresByCity(String city);

    TheatreResponse getTheatreById(long id );
}
