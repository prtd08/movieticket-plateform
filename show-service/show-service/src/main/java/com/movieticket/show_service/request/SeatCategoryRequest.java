package com.movieticket.show_service.request;

import com.movieticket.show_service.entity.SeatInventory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatCategoryRequest {
    @NotNull private SeatInventory.SeatCategory category;
    @NotNull @Min(1) private Integer totalSeats;
    @NotNull @DecimalMin("0.01") private BigDecimal price;
}