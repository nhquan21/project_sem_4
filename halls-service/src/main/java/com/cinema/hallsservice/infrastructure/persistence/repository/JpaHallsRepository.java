package com.cinema.hallsservice.infrastructure.persistence.repository;

import com.cinema.hallsservice.infrastructure.persistence.HallsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaHallsRepository extends JpaRepository<HallsEntity, Long> {
    Optional<HallsEntity> findHallByPublicId(UUID publicId);
    void deleteHallByPublicId(UUID publicId);
}
