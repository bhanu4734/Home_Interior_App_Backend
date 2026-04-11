package com.interiorhub.interiorhub.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomBreakdownDTO {
    private Long roomId;
    private String roomType;
    private String roomName;
    private Integer minRooms;
    private Integer maxRooms;
    private String notes;
}
