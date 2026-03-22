package com.movieticket.show_service.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "screens",
        indexes = {
                @Index(name = "idx_screens_theatre_id", columnList = "theatre_id"),
                @Index(name = "idx_screens_status",     columnList = "status")
        })
@Getter
@Setter
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "theatre_id", nullable = false)
    private Theatre theatre;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "total_capacity", nullable = false)
    private Integer totalCapacity;

    @Column(name = "supported_formats", length = 100)
    private String supportedFormats;

    @Column(name = "seat_layout", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)                    // requires hibernate-types dependency
    private Map<String, Object> seatLayout;

    @Column(name = "status", nullable = false, length = 30)
    private String status = "ACTIVE";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // ── Relationships ──────────────────────────────────────────────
    @OneToMany(mappedBy = "screen",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL)
    private List<Show> shows = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
