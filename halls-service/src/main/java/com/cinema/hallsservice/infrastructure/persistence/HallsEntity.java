package com.cinema.hallsservice.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;
import java.util.UUID;

@Entity(name = "halls")
@Data
@EntityListeners(AuditingEntityListener.class)
public class HallsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "sequence_halls_generator")
    @SequenceGenerator(name = "sequence_halls_generator", sequenceName = "halls_generator",allocationSize = 1)
    @Column(name = "id")
    private Long id;

    @Column(name = "name",unique = true,nullable = false)
    private String name;

    @UuidGenerator
    @Column(name = "public_id")
    private UUID publicId;

    @Column(name = "capacity",nullable = false)
    private int capacity;

    @CreatedDate
    @Column(name = "created_date")
    private Date createdDate;

    @LastModifiedDate
    @Column(name = "last_modified_Date")
    private Date lastModifiedDate;
}
