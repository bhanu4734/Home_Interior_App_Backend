package com.interiorhub.interiorhub.entity;

import com.interiorhub.interiorhub.enums.DesignSessionState;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_design_session")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDesignSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Authenticated user
    @Column(nullable = false)
    private Long userId;

    // Home being designed
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "home_profile_id", nullable = false)
    private HomeProfile homeProfile;

    // Selected house-level design
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "design_template_id")
    private DesignTemplate designTemplate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DesignSessionState state;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
