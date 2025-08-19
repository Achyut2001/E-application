package com.tdit.controller;


import com.tdit.feignclient.WishlistFeignClient;
import com.tdit.model.Product;
import com.tdit.model.ProductRequestDTO;
import com.tdit.model.UserDto;
import com.tdit.model.Userdata;
import com.tdit.service.LocationAvailabilityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private LocationAvailabilityService locationAvailabilityService;

	//  1. Get wishlist items NOT available at user's pincode
	@PostMapping("/wishlist/unavailable")
	public ResponseEntity<List<Product>> getUnavailableWishlistItems(@RequestBody UserDto userDto) {
		List<Product> unavailableProducts = locationAvailabilityService.getUnavailableWishlistItems(userDto);
		return ResponseEntity.ok(unavailableProducts);
	}

	//  2. Check if a product is available at the user's pincode
	@PostMapping("/product/check")
	public ResponseEntity<Boolean> checkProductAvailability(@RequestBody ProductRequestDTO request) {
		boolean isAvailable = locationAvailabilityService.checkAvailabilty(request.getName());
		return ResponseEntity.ok(isAvailable);
	}

	//  3. Check if any seller delivers to a specific pincode
	@GetMapping("/pincode/{pinCode}")
	public ResponseEntity<Boolean> checkAvailabilityByPincode(@PathVariable String pinCode) {
		boolean isAvailable = locationAvailabilityService.checkAvailabilty(pinCode);
		return ResponseEntity.ok(isAvailable);
	}
}
