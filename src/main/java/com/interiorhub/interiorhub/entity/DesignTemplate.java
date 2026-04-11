package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "design_template")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DesignTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "home_type", nullable = false)
    private String homeType; // 1BHK, 2BHK, 3BHK, VILLA

    @Column(name = "budget_level", nullable = false)
    private String budgetLevel; // LOW, MEDIUM, PREMIUM

    @Column(nullable = false)
    private String priority; // STORAGE, AESTHETICS, BUDGET

    @Column(name = "style")
    private String style; // MODERN, MINIMAL, LUXURY

    @Column(name = "has_balcony")
    private Boolean hasBalcony;

    @Column(name = "has_garden")
    private Boolean hasGarden;

    @Column(name = "has_parking")
    private Boolean hasParking;

    @Column(name = "active")
    private Boolean active = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
