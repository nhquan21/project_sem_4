package com.cinema.movieservice.infrastructure.persistence.mapper;


import com.cinema.movieservice.infrastructure.persistence.MovieEntity;
import com.cinema.movieservice.infrastructure.persistence.dto.MovieRequest;
import com.cinema.movieservice.infrastructure.persistence.dto.MovieResponse;
import com.cinema.movieservice.model.Movie;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MovieMapper {
    Movie toMovie(MovieEntity entity);
    MovieEntity toMovieEntity(Movie movie);

    Movie toDomain(MovieRequest request);

    MovieResponse toMovieResponse(Movie movie);
}
