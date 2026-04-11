package com.interiorhub.interiorhub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BOQItemDTO {
    private String item;
    private String qty;
    private Double cost;
}
