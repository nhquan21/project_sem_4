package com.cinema.showtimesservice.intractructure.persistence.repository;

import com.cinema.showtimesservice.intractructure.persistence.ShowtimeEntity;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaShowtimeRepository extends JpaRepository<ShowtimeEntity,Long> {
    List<ShowtimeEntity> findByMovieId(String movieId);
    @Query("""
        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
        FROM ShowtimeEntity s
        WHERE s.movieId = :movieId
          AND (s.startTime < :endTime AND s.endTime > :startTime)
    """)
    boolean existsByMovieIdAndTimeOverlap(
            String movieId,
            Date startTime,
            Date endTime
    );
    @Query("""
        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
        FROM ShowtimeEntity s
        WHERE s.hallId = :hallId
          AND (s.startTime < :endTime AND s.endTime > :startTime)
    """)
    boolean existsByHallIdAndTimeOverlap(
            Long hallId,
            Date startTime,
            Date endTime
    );
    Optional<ShowtimeEntity> findByPublicId(UUID publicId);
}
