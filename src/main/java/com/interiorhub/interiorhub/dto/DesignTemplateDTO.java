package com.interiorhub.interiorhub.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DesignTemplateDTO {
    private Long designId;
    private String name;
    private String description;
    private String homeType;
    private String budgetLevel;
    private String style;
    private String priority;
    private Integer numberOfRooms;
    private List<String> imageUrls;
}