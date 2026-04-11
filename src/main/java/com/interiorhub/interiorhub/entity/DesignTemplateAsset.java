package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "design_template_asset")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DesignTemplateAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "design_template_id", nullable = false)
    private DesignTemplate designTemplate;

    @ManyToOne
    @JoinColumn(name = "design_asset_id", nullable = false)
    private DesignAsset designAsset;
}
