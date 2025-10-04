package com.cinema.bookingseatsservice.persistence;


import com.cinema.bookingseatsservice.persistence.dto.StatusType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Table(name = "booking_seats")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingSeatEntity {
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "sequence_booking_seats_generator")
    @SequenceGenerator(name = "sequence_booking_seats_generator", sequenceName = "booking_seats_generator",allocationSize = 1)
    @Id
    private Long id;

    @Column(name = "booking_id",nullable = false)
    private Long bookingId;

    @Column(name = "showtime_id",nullable = false)
    private Long showtimeId;

    @Column(name = "seat_id",nullable = false)
    private Long seatIds;

    @Column(name = "price",nullable = false)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status")
    private StatusType bookingStatus;

    @Column(name = "created_date")
    private Instant createdDate;


}
