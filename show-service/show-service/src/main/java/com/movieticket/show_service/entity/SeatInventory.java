package com.movieticket.show_service.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "seat_inventory",
        uniqueConstraints = {
                @UniqueConstraint(
                        name        = "uk_show_seat",
                        columnNames = {"show_id", "seat_id"}
                )
        })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class SeatInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seat_inv_seq")
    @SequenceGenerator(
            name           = "seat_inv_seq",
            sequenceName   = "seat_inventory_id_seq",
            allocationSize = 1
    )
    private Long id;

    @ManyToOne
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    @Column(name = "seat_id", nullable = false, length = 10)
    private String seatId;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 20)
    private SeatCategory category;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;


    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private SeatStatus status = SeatStatus.AVAILABLE;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum SeatCategory {
        RECLINER,
        PREMIUM,
        REGULAR
    }

    public enum SeatStatus {
        AVAILABLE,
        RESERVED,    // held temporarily — user in payment flow
        BOOKED,      // payment confirmed
        BLOCKED      // blocked by theatre admin (broken seat etc.)
    }
}