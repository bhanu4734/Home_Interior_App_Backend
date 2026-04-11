package com.interiorhub.interiorhub.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    @GetMapping("/pricing")
    public ResponseEntity<?> getLocalPricing(@RequestParam String pincode) {
        // Placeholder to fetch actual local vendor pricing, or fallback if none exist
        return ResponseEntity.ok(Map.of(
            "pincode", pincode,
            "status", "No local vendors found. Using national average online procurement pricing."
        ));
    }
}
