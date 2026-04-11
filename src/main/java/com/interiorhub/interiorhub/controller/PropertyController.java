package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.dto.HomeDefinitionRequestDTO;
import com.interiorhub.interiorhub.entity.HomeProfile;
import com.interiorhub.interiorhub.service.HomeProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.Map;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final HomeProfileService homeProfileService;

    @PostMapping("/home")
    public ResponseEntity<HomeProfile> defineHomeAndRooms(@RequestBody HomeDefinitionRequestDTO request) {
        HomeProfile savedProfile = homeProfileService.defineHomeAndRooms(request);
        return ResponseEntity.ok(savedProfile);
    }

    @PostMapping("/{propertyId}/upload-floorplan")
    public ResponseEntity<?> uploadFloorPlan(@PathVariable Long propertyId, @RequestParam("file") MultipartFile file) {
        // Placeholder for AI Vision uploading logic
        // This will eventually push to S3, trigger Python SQS, etc.
        return ResponseEntity.ok(Map.of("message", "Floor plan uploaded successfully, processing initiated."));
    }

    @PutMapping("/{propertyId}/rooms/{roomId}/dimensions")
    public ResponseEntity<?> updateRoomDimensions(
            @PathVariable Long propertyId, 
            @PathVariable Long roomId, 
            @RequestBody Map<String, Double> dimensions) {
        // Placeholder for manually updating room dimensions
        return ResponseEntity.ok(Map.of("message", "Room dimensions updated"));
    }
}
