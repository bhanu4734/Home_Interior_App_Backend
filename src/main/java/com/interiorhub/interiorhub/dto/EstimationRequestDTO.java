package com.interiorhub.interiorhub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstimationRequestDTO {
    private Double lengthFt;
    private Double heightFt;
    private String qualityTier; // "Economy" or "Premium"
    private String pincode; // for local pricing lookup
}
