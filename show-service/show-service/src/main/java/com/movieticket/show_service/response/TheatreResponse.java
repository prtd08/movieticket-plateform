package com.movieticket.show_service.response;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public  class TheatreResponse {
    private long id;
    private String name;
    private String city;
    private String address;
    private String amenities;
    private String status;
    private List<ScreenSummary> screens;
}



