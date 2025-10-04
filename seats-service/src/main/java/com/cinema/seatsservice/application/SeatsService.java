package com.cinema.seatsservice.application;

import com.cinema.seatsservice.exception.SeatsNotFoundException;
import com.cinema.seatsservice.hallsClient.HallsClient;
import com.cinema.seatsservice.hallsClient.HallsResponse;
import com.cinema.seatsservice.infrastructure.presistence.SeatsEntity;
import com.cinema.seatsservice.infrastructure.presistence.dto.*;
import com.cinema.seatsservice.infrastructure.presistence.mapper.SeatsMapper;
import com.cinema.seatsservice.infrastructure.presistence.repository.JpaSeatsRepository;
import com.cinema.seatsservice.model.Seats;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SeatsService {
    @Autowired
    private JpaSeatsRepository jpaSeatsRepository;
    @Autowired
    private SeatsMapper seatsMapper;
    @Autowired
    private HallsClient hallsClient;
    @Autowired
    private SeatPricePolicy seatPricePolicy;
    @Transactional(readOnly = true)
    public List<SeatsResponse> findAllSeats() {
        return jpaSeatsRepository.findAll()
                .stream()
                .map(seatsMapper::toSeats)
                .map(seatsMapper::toSeatsResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<UUID> create(SeatsRequest request) {
        System.out.println(request.getPublicId()+"-------------//--");

        // 1. Tìm hall
        HallsResponse hall = hallsClient.findByHallId(request.getPublicId());
        System.out.println(hall.getName()+"----------");
        int capacity = hall.getCapacity();

        // 2. Giả sử chia 10 hàng
        int rows = 10;
        int cols = capacity / rows;

        List<UUID> publicIds = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            char rowChar = (char) ('A' + r); // A, B, C...
            for (int c = 1; c <= cols; c++) {
                SeatsEntity seat = new SeatsEntity();
                seat.setHallId(hall.getId());
                seat.setSeatNumber(rowChar + String.valueOf(c)); // VD: A1
                seat.setRowNumber(String.valueOf(rowChar));

                // ✅ Quy tắc phân loại ghế
                SeatType seatType;
                if (r < 2) { // Hàng A-B là VIP
                    seatType = SeatType.VIP;
                } else if (r >= 2 && r < 4) { // Hàng C-D là COUPLE
                    seatType = SeatType.COUPLE;
                } else { // Còn lại NORMAL
                    seatType = SeatType.NORMAL;
                }

                seat.setSeatType(seatType);
                seat.setPrice(seatPricePolicy.getPrice(seatType)); // ✅ Lấy giá từ policy
                seat.setActive(true);
                seat.setPosition("Row " + rowChar + " Seat " + c);
                seat.setPublicId(UUID.randomUUID());

                jpaSeatsRepository.save(seat);
                publicIds.add(seat.getPublicId());
            }
        }

        return publicIds;
    }

    public List<SeatsResponse> findByHallIdAndActiveTrue(Long hallId) {
        return jpaSeatsRepository.findByHallIdAndActiveTrue(hallId)
                .stream()
                .map(seatsMapper::toSeats)
                .map(seatsMapper::toSeatsResponse)
                .collect(Collectors.toList());
    }

    public SeatsResponse findBySeatNumber(String seatNumber) throws SeatsNotFoundException {
        SeatsEntity entity = jpaSeatsRepository.findBySeatNumber(seatNumber)
                .orElseThrow(() -> new SeatsNotFoundException("Seat not found: " + seatNumber));
        Seats domain = seatsMapper.toSeats(entity);
        return seatsMapper.toSeatsResponse(domain);
    }
    @Transactional(readOnly = true)
    public SeatPriceResponse calculatePrice(List<Long> seatIds) throws SeatsNotFoundException {
        var seats = jpaSeatsRepository.findAllById(seatIds);

        if (seats.isEmpty()) {
            throw new SeatsNotFoundException("Seats not found with ids: " + seatIds);
        }

        var seatResponses = seats.stream()
                .map(seatsMapper::toSeats)
                .map(seatsMapper::toSeatsResponse)
                .toList();

        var total = seats.stream()
                .map(SeatsEntity::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new SeatPriceResponse(seatResponses, total);
    }
}
