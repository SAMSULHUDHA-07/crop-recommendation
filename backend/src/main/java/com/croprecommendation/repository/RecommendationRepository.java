package com.croprecommendation.repository;

import com.croprecommendation.model.Recommendation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecommendationRepository extends MongoRepository<Recommendation, String> {
    
    List<Recommendation> findByRequestLocation(String location);
    
    List<Recommendation> findByRequestSeason(String season);
}
