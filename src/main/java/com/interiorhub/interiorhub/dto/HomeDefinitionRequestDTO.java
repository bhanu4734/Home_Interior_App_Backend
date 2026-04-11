package com.interiorhub.interiorhub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HomeDefinitionRequestDTO {
    private Long userId; // The ID of the authenticated user
    private String homeType; // e.g. "2BHK", "3BHK"
    private String city;
    private Double totalArea;
    private List<RoomDefinitionDTO> rooms;
}
