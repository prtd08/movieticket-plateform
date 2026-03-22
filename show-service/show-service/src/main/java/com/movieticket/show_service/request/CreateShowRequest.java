package com.movieticket.show_service.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public  class CreateShowRequest {
@NotNull
    private String movieId;
@jakarta.validation.constraints.NotNull
private long screenId;
   @jakarta.validation.constraints.NotNull
   private LocalDate showDate;
  @jakarta.validation.constraints.NotNull
  private LocalTime showTime;
   private String language;
  private String format;
    @NotEmpty
    @Valid
    private List<SeatCategoryRequest> seatCategories;
    @NotNull(message = "basePrice is required")
    @Positive(message = "basePrice must be greater than 0")
    private BigDecimal basePrice;
}