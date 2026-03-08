package com.croprecommendation.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "recommendations")
public class Recommendation {
    
    @Id
    private String id;
    
    private CropRecommendationRequest request;
    
    private CropRecommendationResult result;
    
    private LocalDateTime timestamp;
    
    public Recommendation(CropRecommendationRequest request, CropRecommendationResult result) {
        this.request = request;
        this.result = result;
        this.timestamp = LocalDateTime.now();
    }
}
