
package com.movieticket.show_service.entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "theatres",
        indexes = {
                @Index(name = "idx_theatres_city_id", columnList = "city_id"),
                @Index(name = "idx_theatres_partner",  columnList = "partner_id"),
                @Index(name = "idx_theatres_status",   columnList = "status")
        })
@Getter                      // generates all getters
@Setter                      // generates all setters
@Builder                     // generates builder pattern
@NoArgsConstructor           // generates no-arg constructor (required by JPA)
@AllArgsConstructor          // generates all-arg constructor (required by @Builder)
@ToString(exclude = {"screens"})   // excludes lazy collections from toString
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "partner_id", nullable = false)
    private Long partnerId;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(name = "pincode", length = 10)
    private String pincode;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "amenities", columnDefinition = "TEXT")
    private String amenities;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private TheatreStatus status = TheatreStatus.ACTIVE;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "theatre",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL)
    private List<Screen> screens = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum TheatreStatus { ACTIVE, INACTIVE, UNDER_MAINTENANCE }
}