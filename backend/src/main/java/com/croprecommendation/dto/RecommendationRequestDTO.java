package com.croprecommendation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationRequestDTO {
    
    private Double temperature;
    
    private Double humidity;
    
    private Double rainfall;
    
    private String soilType;
    
    private String location;
    
    private String season;
}
