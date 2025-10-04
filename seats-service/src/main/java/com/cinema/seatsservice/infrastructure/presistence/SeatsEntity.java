package com.cinema.seatsservice.infrastructure.presistence;

import com.cinema.seatsservice.infrastructure.presistence.dto.SeatType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Entity
@Data
@Table(name = "seats")
@EntityListeners(AuditingEntityListener.class)
public class SeatsEntity {
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "sequence_seats_generator")
    @SequenceGenerator(name = "sequence_seats_generator",sequenceName = "seats_generator",allocationSize = 1)
    @Id
    @Column(name = "id")
    private Long id;

    @UuidGenerator
    @Column(name = "public_id")
    private UUID publicId;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(name = "row_number", nullable = false)
    private String rowNumber;

    @Column(name = "hall_id",nullable = false)
    private Long hallId;

    @Enumerated(EnumType.STRING)
    @Column(name = "seat_type")
    private SeatType seatType;

    @Column(name = "position")
    private String position;

    @Column(name = "is_active")
    private boolean active;

    @Column(name = "price")
    private BigDecimal price;

    @CreatedDate
    @Column(name = "created_date")
    private Date createdDate;

    @LastModifiedDate
    @Column(name = "last_modified_date")
    private Date lastModifiedDate;
}
