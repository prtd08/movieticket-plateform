package com.movieticket.show_service.repository;

import com.movieticket.show_service.entity.Show;
import com.movieticket.show_service.response.ShowResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {



            @Query("""
                         SELECT DISTINCT s FROM Show s
                                 JOIN FETCH s.theatre t
                                 JOIN FETCH s.city c
                                 JOIN FETCH s.screen sc
                                 LEFT JOIN FETCH s.seatInventories si
                                 WHERE s.movieId  = :movieId
                                 AND   c.name     = :city
                                 AND   s.showDate = :date
                                 AND   s.status   = :status
                                 ORDER BY t.name, s.showTime
                    """)

    List<Show> getAvailableShows(@Param("movieId") String movieId, @Param("city") String city, @Param("date") LocalDate date, @Param("status") Show.ShowStatus status);


    Optional<Show> findByIdAndTheatreId(long showId, long theatreId);
}
