package com.cinema.movieservice.infrastructure.persistence.repository;

import com.cinema.movieservice.infrastructure.persistence.MovieEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaMovieRepository extends MongoRepository<MovieEntity,String> {
}
