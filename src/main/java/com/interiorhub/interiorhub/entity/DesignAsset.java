package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "design_asset")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DesignAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cloudinary_public_id", nullable = false)
    private String cloudinaryPublicId;

    @Column(name = "asset_url", nullable = false, columnDefinition = "TEXT")
    private String assetUrl;

    @Column(name = "asset_type")
    private String assetType; // IMAGE, VIDEO, THUMBNAIL

    @Column(name = "room_type")
    private String roomType; // HALL, BEDROOM, KITCHEN

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
