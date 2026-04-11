package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.dto.BOQResponseDTO;
import com.interiorhub.interiorhub.dto.EstimationRequestDTO;
import com.interiorhub.interiorhub.service.EstimationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estimations")
@RequiredArgsConstructor
public class EstimationController {

    private final EstimationService estimationService;

    @PostMapping("/calculate")
    public ResponseEntity<BOQResponseDTO> calculateWardrobeCost(@RequestBody EstimationRequestDTO request) {
        BOQResponseDTO boq = estimationService.estimateWardrobeCost(
                request.getLengthFt(),
                request.getHeightFt(),
                request.getQualityTier(),
                request.getPincode()
        );
        return ResponseEntity.ok(boq);
    }
}
