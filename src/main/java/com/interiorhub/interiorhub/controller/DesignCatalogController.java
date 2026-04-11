package com.interiorhub.interiorhub.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class DesignCatalogController {

    @GetMapping("/recipes")
    public ResponseEntity<?> getMaterialRecipes() {
        // Placeholder to return available recipes 
        // e.g. "Economy Wardrobe": { "ply": "Commercial", "finish": "Std Laminate" }
        return ResponseEntity.ok(List.of());
    }
}
