package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "room")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "home_profile_id", nullable = false)
    private HomeProfile homeProfile;

    private String roomType; // HALL, BEDROOM, KITCHEN
    private String roomName;
    private Double area;
    private Double lengthFt;
    private Double widthFt;
    private Double heightFt;

    private String roomImageUrl;
    @Column(columnDefinition = "TEXT")
    private String generatedDesignUrl;

    @ManyToOne
    @JoinColumn(name = "design_template_id")
    private DesignTemplate designTemplate;
}
