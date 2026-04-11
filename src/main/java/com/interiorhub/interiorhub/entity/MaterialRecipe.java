package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "material_recipe")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaterialRecipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String designItem; // e.g., 'Modular Wardrobe 2-Door'
    private String qualityTier; // e.g., 'Premium', 'Economy'
    private String baseMaterial; // e.g., 'Marine Ply 18mm'
    private String finishMaterial; // e.g., 'High Gloss Laminate'
    private String hardwareKit;
}
