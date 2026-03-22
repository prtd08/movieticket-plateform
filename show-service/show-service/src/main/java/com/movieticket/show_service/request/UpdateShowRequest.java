package com.movieticket.show_service.request;

import lombok.*;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateShowRequest {
    private LocalTime showTime;
    private String status;
}