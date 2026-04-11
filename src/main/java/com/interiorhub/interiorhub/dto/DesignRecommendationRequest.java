package com.interiorhub.interiorhub.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DesignRecommendationRequest {
    private String homeType;      // 1BHK, 2BHK, VILLA
    private String budgetLevel;   // LOW, MEDIUM, PREMIUM
    private String style;         // MODERN, MINIMAL, LUXURY
    private String priority;      // STORAGE, AESTHETICS, BUDGET
    private Integer numberOfRooms; // total number of rooms user has
}
