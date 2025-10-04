package com.cinema.showtimesservice.application;

import com.cinema.showtimesservice.exception.ShowtimeEntityNotFoundException;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeRequest;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeResponse;
import com.cinema.showtimesservice.intractructure.persistence.mapper.ShowtimeMapper;
import com.cinema.showtimesservice.intractructure.persistence.repository.JpaShowtimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ShowtimeService {
    @Autowired
    private JpaShowtimeRepository jpaShowtimeRepository;

    @Qualifier("showtimeMapperImpl")
    @Autowired
    private ShowtimeMapper mapper;
    public Optional<ShowtimeResponse> create(ShowtimeRequest request) {
        var showtime = mapper.toDomain(request);
        boolean movieExists = jpaShowtimeRepository.existsByMovieIdAndTimeOverlap(
                showtime.getMovieId(),
                showtime.getStartTime(),
                showtime.getEndTime()
        );

        if (movieExists) {
            throw new IllegalArgumentException("Phim này đã có suất chiếu trong khoảng thời gian trên!");
        }
        boolean hallExists = jpaShowtimeRepository.existsByHallIdAndTimeOverlap(
                showtime.getHallId(),
                showtime.getStartTime(),
                showtime.getEndTime()
        );

        if (hallExists) {
            throw new IllegalArgumentException("Phòng này đã có suất chiếu trong khoảng thời gian trên!");
        }
        var object = mapper.toShowtimeEntity(showtime);
        jpaShowtimeRepository.save(object);
        return Optional.ofNullable(mapper.toShowtimeResponse(showtime));
    }

    public void delete(UUID publicId) {
        var showtimeEntity = jpaShowtimeRepository.findByPublicId(publicId)
                .orElseThrow(()-> new ShowtimeEntityNotFoundException(String.format("No showtime found with the provided ID: %s", publicId)));
        jpaShowtimeRepository.deleteById(showtimeEntity.getId());
    }

    public List<ShowtimeResponse> findAll() {
        return jpaShowtimeRepository.findAll()
                .stream()
                .map(mapper::toShowtime)
                .map(mapper::toShowtimeResponse)
                .collect(Collectors.toList());
    }

    public ShowtimeResponse findById(UUID publicId) {
        return jpaShowtimeRepository
                .findByPublicId(publicId)
                .map(mapper::toShowtime)
                .map(mapper::toShowtimeResponse)
                .orElseThrow(()-> new ShowtimeEntityNotFoundException("Showtime not found with ID:: " + publicId));
    }

    public List<ShowtimeResponse> findByMovieId(String movieId) {
        return jpaShowtimeRepository.findByMovieId(movieId)
                .stream()
                .map(mapper::toShowtime)
                .map(mapper::toShowtimeResponse)
                .collect(Collectors.toList());
    }

}
