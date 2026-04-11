package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "design_template_room")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DesignTemplateRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "design_template_id", nullable = false)
    private DesignTemplate designTemplate;

    @Column(name = "room_type", nullable = false)
    private String roomType; // HALL, BEDROOM, KITCHEN

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "min_rooms")
    private Integer minRooms = 1;

    @Column(name = "max_rooms")
    private Integer maxRooms = 10;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
