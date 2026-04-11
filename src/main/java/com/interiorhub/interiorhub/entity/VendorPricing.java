package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vendor_pricing")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendorPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pincode;
    private String materialName;
    private String unit; // 'sqft', 'sheet', 'piece'
    private Double pricePerUnit;
    
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
    
    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        lastUpdated = LocalDateTime.now();
    }
}
