package com.movieticket.show_service.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatStatus {
    private String seatId;
    private String category;
    private BigDecimal price;
    private String status;  // AVAILABLE, HELD, BOOKED
}
