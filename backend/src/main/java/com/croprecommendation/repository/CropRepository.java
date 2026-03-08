package com.croprecommendation.repository;

import com.croprecommendation.model.Crop;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CropRepository extends MongoRepository<Crop, String> {
    
    List<Crop> findBySeason(String season);
    
    List<Crop> findBySuitableSoilType(String soilType);
    
    List<Crop> findByLocation(String location);
}
