package com.tdit.controller;

import com.tdit.model.Product;
import com.tdit.service.LocationAvailabilityService;
import com.tdit.ClientApp.ClientApp;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/serviceability")
@Slf4j
public class LocationController {

	@Autowired
	private LocationAvailabilityService locationAvailability;

	@Autowired
	private ClientApp clientapp;

	//  Check which wishlist products are NOT available for given user
/*	@GetMapping("/wishlist/unavailable/{userId}")
	public ResponseEntity<List<Product>> getUnavailableWishlistProducts(@PathVariable("userId") Integer userId) {
		try {
			List<Product> unavailableProducts = locationAvailability.getUnavailableWishlistItemsByUserId(userId);
			return ResponseEntity.ok(unavailableProducts);
		} catch (Exception e) {
			log.error("Error fetching unavailable wishlist products: {}", e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}*/

	//  Check product availability using userId and productId
	@GetMapping("/check/{userId}/{productId}")
	public ResponseEntity<String> checkProductAvailability(@PathVariable("userId") Integer userId,
														   @PathVariable("productId") Integer productId) {
		try {
			String response = clientapp.processRequest(userId, productId);
			log.info("Product availability response: {}", response);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			log.error("Error checking product availability: {}", e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occurred");
		}
	}

	//  Check service availability using pincode (use different path to avoid conflict)
	@GetMapping("/check-by-pin/{pinCode}")
	public ResponseEntity<String> checkServiceAvailabilityByPin(@PathVariable("pinCode") String pinCode) {
		log.debug("Checking availability for pincode: {}", pinCode);
		try {
			String response = clientapp.processRequest(pinCode);
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			log.error("Error checking location availability: {}", e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred.");
		}
	}
}
