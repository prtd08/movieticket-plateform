package com.movieticket.show_service.service;

import com.movieticket.show_service.entity.City;
import com.movieticket.show_service.entity.Show;
import com.movieticket.show_service.entity.Theatre;
import com.movieticket.show_service.request.CreateShowRequest;
import com.movieticket.show_service.request.UpdateShowRequest;
import com.movieticket.show_service.response.ShowResponse;

import java.time.LocalDate;
import java.util.List;


public interface ShowService {

    List<ShowResponse> getShowsByMovieCityDate(String movieID, String city, LocalDate date);


    ShowResponse createShow(long theatreId, CreateShowRequest request);
    ShowResponse updateShow(long theatreId, long showId, UpdateShowRequest request);

    void cancelShow(long theatreId,long showId);

}
