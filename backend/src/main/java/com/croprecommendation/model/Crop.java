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
@Document(collection = "crops")
public class Crop {
    
    @Id
    private String id;
    
    private String name;
    
    private Double optimalTemperature;
    
    private Double optimalHumidity;
    
    private Double optimalRainfall;
    
    private String suitableSoilType;
    
    private String season;
    
    private String yieldEstimate;
    
    private Integer growingPeriod;
    
    private Double marketPrice;
    
    private String location;
}
