package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.dto.DesignRecommendationRequest;
import com.interiorhub.interiorhub.dto.DesignTemplateDTO;
import com.interiorhub.interiorhub.dto.RoomBreakdownDTO;
import com.interiorhub.interiorhub.service.DesignTemplateService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/designs")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class DesignTemplateController {

    private static final Logger log =
            LoggerFactory.getLogger(DesignTemplateController.class);

    private final DesignTemplateService designTemplateService;


    @GetMapping("/recommendations")
    public ResponseEntity<List<DesignTemplateDTO>> getRecommendations(

            @RequestParam(required = false) String homeType,
            @RequestParam(required = false) String budgetLevel,
            @RequestParam(required = false) String style,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) Integer numberOfRooms

    ) {

        log.info("Fetching recommendations: {}, {}, {}, {}, {}",
                homeType, budgetLevel, style, priority, numberOfRooms);


        DesignRecommendationRequest request =
                new DesignRecommendationRequest(
                        homeType,
                        budgetLevel,
                        style,
                        priority,
                        numberOfRooms
                );


        List<DesignTemplateDTO> response =
                designTemplateService.getRecommendations(request);


        return ResponseEntity.ok(response);

    }

    @GetMapping("/recommendations/home/{homeProfileId}")
    public ResponseEntity<List<DesignTemplateDTO>> getRecommendationsForHomeProfile(
            @PathVariable Long homeProfileId
    ) {
        log.info("Fetching recommendations for HomeProfile: {}", homeProfileId);
        List<DesignTemplateDTO> response =
                designTemplateService.getRecommendationsForHomeProfile(homeProfileId);
        return ResponseEntity.ok(response);
    }



    @GetMapping("/{id}/room-breakdown")
    public ResponseEntity<List<RoomBreakdownDTO>> getRoomBreakdown(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                designTemplateService.getRoomBreakdown(id)
        );

    }



    @PostMapping("/{id}/select")
    public ResponseEntity<DesignTemplateDTO> selectDesign(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                designTemplateService.selectDesign(id)
        );

    }

}