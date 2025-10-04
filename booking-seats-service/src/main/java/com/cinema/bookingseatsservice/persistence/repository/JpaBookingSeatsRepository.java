package com.cinema.bookingseatsservice.persistence.repository;

import com.cinema.bookingseatsservice.persistence.BookingSeatEntity;
import com.cinema.bookingseatsservice.persistence.dto.StatusType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaBookingSeatsRepository extends JpaRepository<BookingSeatEntity, Long> {

    List<BookingSeatEntity> findByShowtimeId(Long showtimeId);

    List<BookingSeatEntity> findByBookingId(Long bookingId);

    boolean existsByShowtimeIdAndSeatIdsAndBookingStatusIn(Long showtimeId, Long seatsId, List<StatusType> statuses);
}
