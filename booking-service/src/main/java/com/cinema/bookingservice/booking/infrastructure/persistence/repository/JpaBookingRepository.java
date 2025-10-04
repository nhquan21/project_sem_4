package com.cinema.bookingservice.booking.infrastructure.persistence.repository;

import com.cinema.bookingservice.booking.infrastructure.persistence.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaBookingRepository extends JpaRepository<BookingEntity, Long> {
    Optional<BookingEntity> findByConfirmationCode(String confirmationCode);
}
