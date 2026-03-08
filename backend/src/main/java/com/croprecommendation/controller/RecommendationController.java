package com.croprecommendation.controller;

import com.croprecommendation.dto.RecommendationRequestDTO;
import com.croprecommendation.dto.RecommendationResponseDTO;
import com.croprecommendation.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class RecommendationController {
    
    @Autowired
    private RecommendationService recommendationService;
    
    @PostMapping("/recommend")
    public ResponseEntity<RecommendationResponseDTO> getRecommendation(
            @RequestBody RecommendationRequestDTO request) {
        
        RecommendationResponseDTO response = recommendationService.getRecommendation(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Crop Recommendation System is running!");
    }
}
