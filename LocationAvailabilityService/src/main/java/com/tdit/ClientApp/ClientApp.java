package com.tdit.ClientApp;

import com.tdit.SellerRepository.ProductRepo;
import com.tdit.SellerRepository.SellerRepo;
import com.tdit.exceptionhandeling.ProductNotFoundException;
import com.tdit.feignclient.RegistrationClient;
import com.tdit.model.Product;
import com.tdit.model.UserDto;
import com.tdit.service.LocationAvailabilityService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@EnableScheduling
public class ClientApp {

    @Autowired
    private LocationAvailabilityService service;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private SellerRepo sellerRepo;

    @Autowired
    private RegistrationClient registrationClient;

    //  Cached method to check delivery availability by userId and productId
    @Cacheable(value = "serviceAvailability", key = "#userId + '-' + #productId")
    public String checkProductDelivery(Integer userId, Integer productId) throws Exception {
        log.debug("Checking product delivery availability for user {} and product {}", userId, productId);

        // Fetch user from AUTH-SERVICE
        UserDto user = registrationClient.getUserById(Long.valueOf(userId));
        if (user == null || user.getPincode() == null) {
            throw new Exception("User not found or pincode missing");
        }

        // Fetch product from local DB
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not available for given id"));

        // Call service method
        boolean isAvailable = service.checkAvailabilty(user, product);

        String message = isAvailable
                ? " Location is Available for Delivery."
                : " Product can't be delivered to this Location.";

        log.info(message);
        return message;
    }

    //  Optional: Check delivery availability using just pincode
    public String checkDeliveryByPincode(String pincode) {
        boolean isAvailable = service.checkAvailabilty(pincode);
        String message = isAvailable
                ? " Delivery available in this pincode."
                : " Delivery NOT available in this pincode.";
        log.info(message);
        return message;
    }

    // Method to match controller call for userId & productId
    public String processRequest(Integer userId, Integer productId) throws Exception {
        return checkProductDelivery(userId, productId);
    }

    // Method to match controller call for just pinCode
    public String processRequest(String pinCode) {
        return checkDeliveryByPincode(pinCode);
    }

    //  Scheduled Cache Clear: Every 30 mins
    @CacheEvict(value = "serviceAvailability", allEntries = true)
    @Scheduled(cron = "0 0/30 * * * *") // every 30 minutes
    public void clearCache() {
        log.info(" Cache is cleared successfully at scheduled time.");
    }
}
