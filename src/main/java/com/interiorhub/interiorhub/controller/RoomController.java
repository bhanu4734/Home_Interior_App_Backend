package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.entity.DesignTemplate;
import com.interiorhub.interiorhub.entity.Room;
import com.interiorhub.interiorhub.repository.DesignTemplateRepository;
import com.interiorhub.interiorhub.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomRepository roomRepository;
    private final DesignTemplateRepository designTemplateRepository;

    @PutMapping("/{roomId}/design/{designId}")
    public ResponseEntity<?> mapDesignToRoom(
            @PathVariable @NonNull Long roomId,
            @PathVariable @NonNull Long designId) {
        
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        DesignTemplate template = designTemplateRepository.findById(designId)
                .orElseThrow(() -> new RuntimeException("Design template not found"));

        room.setDesignTemplate(template);
        roomRepository.save(room);

        return ResponseEntity.ok(Map.of(
                "message", "Design " + template.getName() + " mapped to room " + room.getRoomName()
        ));
    }

    @PostMapping("/{roomId}/generate-design")
    public ResponseEntity<?> generateMockAiDesign(
            @PathVariable @NonNull Long roomId,
            @RequestParam("file") MultipartFile file) {
        
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        if (room.getDesignTemplate() == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Please map a design template to the room first."));
        }

        // Mocking the AI file upload and Image Generation process:
        // 1. Upload `file` to S3 (roomImageUrl)
        room.setRoomImageUrl("https://mock-s3-bucket.s3.amazonaws.com/uploads/rooms/raw_" + roomId + ".jpg");
        // 2. Call Python Stable Diffusion Service with `roomImageUrl` + `designTemplate` specifications
        // 3. Receive resulting image URL
        String mockGeneratedUrl = "https://mock-s3-bucket.s3.amazonaws.com/ai-renders/generated_" + roomId + "_style_" + room.getDesignTemplate().getStyle() + ".jpg";
        room.setGeneratedDesignUrl(mockGeneratedUrl);
        roomRepository.save(room);

        return ResponseEntity.ok(Map.of(
                "message", "AI Generative Design Process Complete",
                "roomImageUrl", room.getRoomImageUrl(),
                "generatedDesignUrl", room.getGeneratedDesignUrl()
        ));
    }
}
