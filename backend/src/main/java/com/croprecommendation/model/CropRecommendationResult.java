package com.croprecommendation.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CropRecommendationResult {
    
    private String recommendedCrop;
    
    private Double confidence;
    
    private String yieldEstimate;
    
    private Integer growingPeriod;
    
    private Double marketPrice;
    
    private List<String> careInstructions;
    
    private String additionalTips;
    
    private List<AlternativeCrop> alternatives;
}
