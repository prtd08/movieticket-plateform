package com.movieticket.show_service.repository;

import com.movieticket.show_service.entity.Show;
import com.movieticket.show_service.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TheatreRepository  extends JpaRepository<Theatre, Long> {

    @Query("""
            SELECT s FROM Theatre s JOIN FETCH s.city c where c.name =:city and s.status= :status
           """)
     List<Theatre> getAvailableTheatres(@Param("city") String city,@Param("status") Theatre.TheatreStatus status);
}
