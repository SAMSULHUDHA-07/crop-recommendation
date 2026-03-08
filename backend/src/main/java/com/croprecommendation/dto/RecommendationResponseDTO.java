package com.croprecommendation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationResponseDTO {
    
    private String crop;
    
    private Double confidence;
    
    private String yieldEstimate;
    
    private Integer growingPeriod;
    
    private Double marketPrice;
    
    private List<String> careInstructions;
    
    private String additionalTips;
    
    private List<AlternativeCropDTO> alternatives;
}
