package com.movieticket.show_service.response;

import com.movieticket.show_service.entity.SeatInventory;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowResponse {


        private Long showId;
        private String movieId;
        private Long theatreId;
        private String theatreName;
        private String city;
        private LocalDate showDate;
        private LocalTime showTime;
        private String language;
        private String format;
        private String status;
        private int totalSeats;
        private int availableSeats;
        private Map<SeatInventory.SeatCategory, BigDecimal> priceMatrix;  // category -> price

        @Override
        public String toString() {
                return "ShowResponse{" +
                        "showId=" + showId +
                        ", movieId='" + movieId + '\'' +
                        ", theatreId=" + theatreId +
                        ", theatreName='" + theatreName + '\'' +
                        ", city='" + city + '\'' +
                        ", showDate=" + showDate +
                        ", showTime=" + showTime +
                        ", language='" + language + '\'' +
                        ", format='" + format + '\'' +
                        ", status='" + status + '\'' +
                        ", totalSeats=" + totalSeats +
                        ", availableSeats=" + availableSeats +
                        ", priceMatrix=" + priceMatrix +
                        '}';
        }

        @Override
        public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                ShowResponse that = (ShowResponse) o;
                return totalSeats == that.totalSeats && availableSeats == that.availableSeats && Objects.equals(showId, that.showId) && Objects.equals(movieId, that.movieId) && Objects.equals(theatreId, that.theatreId) && Objects.equals(theatreName, that.theatreName) && Objects.equals(city, that.city) && Objects.equals(showDate, that.showDate) && Objects.equals(showTime, that.showTime) && Objects.equals(language, that.language) && Objects.equals(format, that.format) && Objects.equals(status, that.status) && Objects.equals(priceMatrix, that.priceMatrix);
        }

        @Override
        public int hashCode() {
                return Objects.hash(showId, movieId, theatreId, theatreName, city, showDate, showTime, language, format, status, totalSeats, availableSeats, priceMatrix);
        }
}
