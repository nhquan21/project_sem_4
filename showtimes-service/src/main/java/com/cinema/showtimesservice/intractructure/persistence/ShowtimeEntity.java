package com.cinema.showtimesservice.intractructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "showtimes")
@Data
@EntityListeners(AuditingEntityListener.class)
public class ShowtimeEntity {
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "squence_showtimes_generator")
    @SequenceGenerator(name = "squence_showtimes_generator",sequenceName = "showtimes_generator",allocationSize = 1)
    @Id
    @Column(name = "id")
    private Long id;

    @UuidGenerator
    @Column(name = "public_id")
    private UUID publicId;

    @Column(name = "start_time")
    private Date startTime;

    @Column(name = "end_time")
    private Date endTime;

    @CreatedDate
    @Column(name = "created_date")
    private Date createdDate;

    @LastModifiedDate
    @Column(name = "last_modified_date")
    private Date lastModifiedDate;

    @Column(name = "movie_id")
    private String movieId;

    @Column(name = "hall_id")
    private Long hallId;

}
