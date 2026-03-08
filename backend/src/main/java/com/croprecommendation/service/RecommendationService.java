package com.croprecommendation.service;

import com.croprecommendation.dto.AlternativeCropDTO;
import com.croprecommendation.dto.RecommendationRequestDTO;
import com.croprecommendation.dto.RecommendationResponseDTO;
import com.croprecommendation.model.*;
import com.croprecommendation.repository.CropRepository;
import com.croprecommendation.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    
    @Autowired
    private CropRepository cropRepository;
    
    @Autowired
    private RecommendationRepository recommendationRepository;
    
    public RecommendationResponseDTO getRecommendation(RecommendationRequestDTO request) {
        // AI-based recommendation logic using rule-based system
        List<Crop> allCrops = cropRepository.findAll();
        
        if (allCrops.isEmpty()) {
            // Initialize default crops if database is empty
            initializeDefaultCrops();
            allCrops = cropRepository.findAll();
        }
        
        // Score each crop based on conditions
        Map<Crop, Double> cropScores = new HashMap<>();
        
        for (Crop crop : allCrops) {
            double score = calculateCropScore(crop, request);
            cropScores.put(crop, score);
        }
        
        // Sort crops by score
        List<Map.Entry<Crop, Double>> sortedCrops = cropScores.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .collect(Collectors.toList());
        
        // Get top recommendation
        Map.Entry<Crop, Double> topCrop = sortedCrops.get(0);
        double maxScore = topCrop.getValue();
        double totalScore = sortedCrops.stream().mapToDouble(Map.Entry::getValue).sum();
        
        double confidence = Math.round((maxScore / totalScore) * 100 * 100.0) / 100.0;
        
        // Build response
        RecommendationResponseDTO response = new RecommendationResponseDTO();
        response.setCrop(topCrop.getKey().getName());
        response.setConfidence(confidence);
        response.setYieldEstimate(topCrop.getKey().getYieldEstimate());
        response.setGrowingPeriod(topCrop.getKey().getGrowingPeriod());
        response.setMarketPrice(topCrop.getKey().getMarketPrice());
        response.setCareInstructions(getCareInstructions(topCrop.getKey().getName()));
        response.setAdditionalTips(getAdditionalTips(topCrop.getKey(), request));
        
        // Add alternatives (top 3 after the first one)
        if (sortedCrops.size() > 1) {
            List<AlternativeCropDTO> alternatives = new ArrayList<>();
            int limit = Math.min(3, sortedCrops.size() - 1);
            
            for (int i = 1; i <= limit; i++) {
                Map.Entry<Crop, Double> entry = sortedCrops.get(i);
                double altConfidence = Math.round((entry.getValue() / totalScore) * 100 * 100.0) / 100.0;
                
                AlternativeCropDTO alt = new AlternativeCropDTO();
                alt.setCrop(entry.getKey().getName());
                alt.setConfidence(altConfidence);
                alternatives.add(alt);
            }
            
            response.setAlternatives(alternatives);
        }
        
        // Save recommendation to database
        saveRecommendation(request, response);
        
        return response;
    }
    
    private double calculateCropScore(Crop crop, RecommendationRequestDTO request) {
        double score = 0;
        
        // Temperature matching (weight: 25%)
        if (crop.getOptimalTemperature() != null && request.getTemperature() != null) {
            double tempDiff = Math.abs(crop.getOptimalTemperature() - request.getTemperature());
            score += Math.max(0, (25 - tempDiff * 2));
        }
        
        // Humidity matching (weight: 20%)
        if (crop.getOptimalHumidity() != null && request.getHumidity() != null) {
            double humidityDiff = Math.abs(crop.getOptimalHumidity() - request.getHumidity());
            score += Math.max(0, (20 - humidityDiff * 0.5));
        }
        
        // Rainfall matching (weight: 20%)
        if (crop.getOptimalRainfall() != null && request.getRainfall() != null) {
            double rainfallDiff = Math.abs(crop.getOptimalRainfall() - request.getRainfall());
            score += Math.max(0, (20 - rainfallDiff * 0.3));
        }
        
        // Soil type matching (weight: 20%)
        if (crop.getSuitableSoilType() != null && request.getSoilType() != null) {
            if (crop.getSuitableSoilType().equalsIgnoreCase(request.getSoilType())) {
                score += 20;
            } else {
                score += 5; // Partial match for flexibility
            }
        }
        
        // Season matching (weight: 15%)
        if (crop.getSeason() != null && request.getSeason() != null) {
            if (crop.getSeason().equalsIgnoreCase(request.getSeason())) {
                score += 15;
            }
        }
        
        return score;
    }
    
    private List<String> getCareInstructions(String cropName) {
        Map<String, List<String>> instructions = new HashMap<>();
        
        instructions.put("rice", Arrays.asList(
            "Maintain 2-5 cm of water level in the field",
            "Apply nitrogen fertilizer in split doses",
            "Control weeds manually or with herbicides",
            "Monitor for blast disease and stem borers"
        ));
        
        instructions.put("wheat", Arrays.asList(
            "Ensure proper drainage to prevent waterlogging",
            "Apply irrigation at critical growth stages",
            "Use balanced fertilization (NPK)",
            "Watch out for rust diseases and aphids"
        ));
        
        instructions.put("maize", Arrays.asList(
            "Maintain optimal plant population",
            "Earthing up at knee-high stage",
            "Regular irrigation during tasseling",
            "Control fall armyworm infestation"
        ));
        
        instructions.put("cotton", Arrays.asList(
            "Use integrated pest management",
            "Avoid water stagnation",
            "Regular monitoring for bollworms",
            "Proper pruning and training"
        ));
        
        instructions.put("soybean", Arrays.asList(
            "Inoculate seeds with rhizobium culture",
            "Maintain weed-free conditions",
            "Irrigate during flowering and pod filling",
            "Monitor for defoliators and pod borers"
        ));
        
        return instructions.getOrDefault(cropName.toLowerCase(), 
            Arrays.asList(
                "Regular monitoring of crop health",
                "Balanced fertilizer application",
                "Proper irrigation management",
                "Timely pest and disease control"
            )
        );
    }
    
    private String getAdditionalTips(Crop crop, RecommendationRequestDTO request) {
        StringBuilder tips = new StringBuilder();
        
        tips.append("Based on your location (").append(request.getLocation()).append("), ");
        tips.append(crop.getName()).append(" is well-suited for ");
        tips.append(request.getSeason()).append(" season. ");
        
        if (request.getTemperature() > crop.getOptimalTemperature() + 5) {
            tips.append("Consider additional irrigation due to higher temperatures. ");
        }
        
        if (request.getRainfall() < crop.getOptimalRainfall() * 0.8) {
            tips.append("Supplemental irrigation will be needed due to lower rainfall. ");
        }
        
        tips.append("Expected market price is ₹").append(crop.getMarketPrice())
            .append(" per quintal. Consider contract farming for better price assurance.");
        
        return tips.toString();
    }
    
    private void saveRecommendation(RecommendationRequestDTO request, RecommendationResponseDTO response) {
        CropRecommendationRequest req = new CropRecommendationRequest();
        req.setTemperature(request.getTemperature());
        req.setHumidity(request.getHumidity());
        req.setRainfall(request.getRainfall());
        req.setSoilType(request.getSoilType());
        req.setLocation(request.getLocation());
        req.setSeason(request.getSeason());
        
        CropRecommendationResult result = new CropRecommendationResult();
        result.setRecommendedCrop(response.getCrop());
        result.setConfidence(response.getConfidence());
        result.setYieldEstimate(response.getYieldEstimate());
        result.setGrowingPeriod(response.getGrowingPeriod());
        result.setMarketPrice(response.getMarketPrice());
        result.setCareInstructions(response.getCareInstructions());
        result.setAdditionalTips(response.getAdditionalTips());
        
        if (response.getAlternatives() != null) {
            List<AlternativeCrop> altCrops = response.getAlternatives().stream()
                .map(alt -> new AlternativeCrop(alt.getCrop(), alt.getConfidence()))
                .collect(Collectors.toList());
            result.setAlternatives(altCrops);
        }
        
        Recommendation recommendation = new Recommendation(req, result);
        recommendationRepository.save(recommendation);
    }
    
    private void initializeDefaultCrops() {
        List<Crop> defaultCrops = Arrays.asList(
            createCrop("Rice", 25.0, 70.0, 150.0, "loamy", "kharif", "4-5 tons/ha", 120, 2000.0),
            createCrop("Wheat", 22.0, 65.0, 80.0, "clay", "rabi", "3-4 tons/ha", 90, 2200.0),
            createCrop("Maize", 28.0, 60.0, 100.0, "sandy", "kharif", "5-6 tons/ha", 100, 1800.0),
            createCrop("Cotton", 30.0, 55.0, 90.0, "black", "kharif", "8-10 quintals/ha", 150, 5500.0),
            createCrop("Soybean", 27.0, 65.0, 110.0, "loamy", "kharif", "2-3 tons/ha", 95, 3500.0),
            createCrop("Sugarcane", 32.0, 75.0, 120.0, "clay", "zaid", "80-100 tons/ha", 365, 290.0),
            createCrop("Groundnut", 28.0, 60.0, 85.0, "sandy", "kharif", "2-3 tons/ha", 105, 4800.0),
            createCrop("Pulses", 26.0, 55.0, 70.0, "loamy", "rabi", "1-2 tons/ha", 85, 5000.0)
        );
        
        cropRepository.saveAll(defaultCrops);
    }
    
    private Crop createCrop(String name, Double temp, Double humidity, Double rainfall, 
                           String soil, String season, String yieldEst, Integer period, Double price) {
        Crop crop = new Crop();
        crop.setName(name);
        crop.setOptimalTemperature(temp);
        crop.setOptimalHumidity(humidity);
        crop.setOptimalRainfall(rainfall);
        crop.setSuitableSoilType(soil);
        crop.setSeason(season);
        crop.setYieldEstimate(yieldEst);
        crop.setGrowingPeriod(period);
        crop.setMarketPrice(price);
        crop.setLocation("Pan India");
        return crop;
    }
}
