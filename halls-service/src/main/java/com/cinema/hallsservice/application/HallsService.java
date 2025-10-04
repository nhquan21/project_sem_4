package com.cinema.hallsservice.application;

import com.cinema.hallsservice.exception.HallsEntityNotFoundException;
import com.cinema.hallsservice.infrastructure.persistence.HallsEntity;
import com.cinema.hallsservice.infrastructure.persistence.dto.HallsRequest;
import com.cinema.hallsservice.infrastructure.persistence.dto.HallsResponse;
import com.cinema.hallsservice.infrastructure.persistence.mapper.HallsMapper;
import com.cinema.hallsservice.infrastructure.persistence.repository.JpaHallsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class HallsService {
    @Autowired
    private JpaHallsRepository jpaHallsRepository;
    @Autowired
    private HallsMapper hallsMapper;

    @Transactional(readOnly = true)
    public List<HallsResponse> findAllHalls() {
        return jpaHallsRepository.findAll()
                .stream()
                .map(hallsMapper::toHalls)
                .map(hallsMapper::toHallsResponse)
                .collect(Collectors.toList());
    }
    public UUID create(HallsRequest hallsRequest) {
        if (hallsRequest == null) {
            throw new IllegalArgumentException("HallsRequest must not be null");
        }
        System.out.println(hallsRequest.toString()+"---------");
        var halls = hallsMapper.toDomain(hallsRequest);
        System.out.println(halls.toString()+"---------");
        var hallsEntity = hallsMapper.toHallsEntity(halls);
        return jpaHallsRepository.save(hallsEntity).getPublicId();
    }

    public Long update(UUID publicId, HallsRequest hallsRequest) {
        var existingHall = jpaHallsRepository.findHallByPublicId(publicId)
                .orElseThrow(() -> new HallsEntityNotFoundException("Hall not found with publicId " + publicId));

        var halls = hallsMapper.toDomain(hallsRequest);
        var hallsEntity = hallsMapper.toHallsEntity(halls);

        hallsEntity.setId(existingHall.getId());

        var updated = jpaHallsRepository.save(hallsEntity);
        return updated.getId();
    }
    @Transactional(readOnly = true)
    public HallsResponse findHallByPublicId(UUID publicId) {
        return jpaHallsRepository.findHallByPublicId(publicId)
                .map(hallsMapper::toHalls)
                .map(hallsMapper::toHallsResponse)
                .orElseThrow(()-> new HallsEntityNotFoundException("Hall not found with id " + publicId));
    }
    public void delete(UUID publicId) {
        var hall = jpaHallsRepository.findHallByPublicId(publicId)
                .orElseThrow(() -> new HallsEntityNotFoundException("Hall not found with id " + publicId));
        jpaHallsRepository.delete(hall);

    }
}
