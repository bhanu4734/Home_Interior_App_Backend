package com.interiorhub.interiorhub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomDefinitionDTO {
    private String roomType; // e.g. "BEDROOM", "KITCHEN"
    private String roomName; // e.g. "Master Bedroom"
    private Double area;
    private Double lengthFt;
    private Double widthFt;
    private Double heightFt;
}
