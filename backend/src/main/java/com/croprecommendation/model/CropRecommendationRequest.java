package com.croprecommendation.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CropRecommendationRequest {
    
    private Double temperature;
    
    private Double humidity;
    
    private Double rainfall;
    
    private String soilType;
    
    private String location;
    
    private String season;
}
