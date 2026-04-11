package com.interiorhub.interiorhub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BOQResponseDTO {
    private Double totalCost;
    private List<BOQItemDTO> breakdown;
}
