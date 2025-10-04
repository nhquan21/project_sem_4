package com.cinema.bookingservice.booking.infrastructure.persistence;

import com.cinema.bookingservice.booking.bookingSeatsClient.BookingSeatsResponse;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.StatusType;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "bookings")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class BookingEntity {
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "sequence_bookings_generator")
    @SequenceGenerator(name = "sequence_bookings_generator",sequenceName = "bookings_generator",allocationSize = 1)
    @Id
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusType status;

    @Column(name = "public_id")
    @UuidGenerator
    private UUID publicId;

    @Column(name = "total_price")
    private BigDecimal totalPrice;

    @Column(name = "confirmation_code",unique = true)
    private String confirmationCode;

    @CreatedDate
    @Column(name = "created_date",updatable = false, nullable = false)
    private Instant createdDate;

    @LastModifiedDate
    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @Column(name = "user_id",updatable = false, nullable = false)
    private Long userId;

    @Column(name = "showtime_id",updatable = false, nullable = false)
    private Long showtimeId;


}
