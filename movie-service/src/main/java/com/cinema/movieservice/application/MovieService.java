package com.cinema.movieservice.application;

import com.cinema.movieservice.configuration.FileUploadService;
import com.cinema.movieservice.exception.MovieException;
import com.cinema.movieservice.infrastructure.persistence.MovieEntity;
import com.cinema.movieservice.infrastructure.persistence.dto.MovieRequest;
import com.cinema.movieservice.infrastructure.persistence.dto.MovieResponse;
import com.cinema.movieservice.infrastructure.persistence.mapper.MovieMapper;
import com.cinema.movieservice.infrastructure.persistence.repository.JpaMovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {
    @Autowired
    private JpaMovieRepository jpaMovieRepository;
    @Autowired
    private MovieMapper movieMapper;
    @Autowired
    private FileUploadService fileUploadService;
    public String create(MovieRequest movieRequest, MultipartFile file) {
        if (file != null && !file.isEmpty()) {
            String fileName = "images/" + fileUploadService.uploadFile(file);
            movieRequest.setImage(fileName);
        }

        var movieDomain = movieMapper.toDomain(movieRequest);
        var movieEntity = movieMapper.toMovieEntity(movieDomain);
        return jpaMovieRepository.save(movieEntity).getId();
    }

    @Transactional(readOnly = true)
    public List<MovieEntity> findAll() {
        return jpaMovieRepository.findAll();
    }

    @Transactional(readOnly = true)
    public MovieResponse findById(String id) {
        return jpaMovieRepository.findById(id)
                .map(movieMapper::toMovie)
                .map(movieMapper::toMovieResponse)
                .orElseThrow(()-> new RuntimeException("Movie not found with ID:: " + id));
    }
    @Transactional
    public void delete(String id) {
        if (!jpaMovieRepository.existsById(id)) {
            throw new MovieException("Movie not found with ID:: " + id);
        }
        jpaMovieRepository.deleteById(id);
    }
}
