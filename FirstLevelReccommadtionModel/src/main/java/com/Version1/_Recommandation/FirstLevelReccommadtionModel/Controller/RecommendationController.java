package com.Version1._Recommandation.FirstLevelReccommadtionModel.Controller;

import com.Version1._Recommandation.FirstLevelReccommadtionModel.Entity.Product;
import com.Version1._Recommandation.FirstLevelReccommadtionModel.Service.RecommendationService;
import com.Version1._Recommandation.FirstLevelReccommadtionModel.feign.LocationClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommandations")
public class RecommendationController {

    @Autowired
    private LocationClient locationClient;

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/check-location/{pin}")
    public ResponseEntity<String> checkLocationAvailability(@PathVariable("pin") Integer pin) {
        String response = locationClient.checkProductAvailability(pin);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{userId}")
    public ResponseEntity<List<Product>> getRecommendations(@PathVariable Long userId) {
        List<Product> recommendedProducts = recommendationService.getRecommendedProducts(userId);
        return ResponseEntity.ok(recommendedProducts);
    }

    @GetMapping("/personalized/{userId}")
    public  ResponseEntity<List<Product>> getPersonalizedRecommendations(@PathVariable Long userId){
        List<Product> personalizedProducts= recommendationService.getPersonalizedRecommendations(userId);
        return ResponseEntity.ok(personalizedProducts);
    }
}
