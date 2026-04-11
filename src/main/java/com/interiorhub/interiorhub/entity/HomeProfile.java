package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "home_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HomeProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String homeType; // 1BHK, 2BHK, VILLA
    private String city;
    private Double totalArea;
    private String floorPlanImageUrl;
    @Column(columnDefinition = "TEXT")
    private String floorPlanVectors; // Store JSON as string
    private String status;

    @OneToMany(mappedBy = "homeProfile", cascade = CascadeType.ALL)
    private List<Room> rooms;
}
