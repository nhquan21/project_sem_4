package com.cinema.seatsservice.infrastructure.presistence.repository;

import com.cinema.seatsservice.infrastructure.presistence.SeatsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface JpaSeatsRepository extends JpaRepository<SeatsEntity,Long> {
    Optional<SeatsEntity> findBySeatNumber(String seatNumber);
    List<SeatsEntity> findByHallIdAndActiveTrue(Long hallId);


}
