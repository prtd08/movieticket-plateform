package com.movieticket.show_service.response;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public  class ScreenSummary {
    private long id;
    private String name;
    private Integer totalCapacity;
    private String supportedFormats;
}