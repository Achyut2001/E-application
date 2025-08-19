package com.tdit.service;

import java.util.List;

import com.tdit.feignclient.WishlistFeignClient;
import com.tdit.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdit.SellerRepository.SellerRepo;

@Service
public class LocationAvailabilityService {
	private final SellerRepo sellerRepo;
	private final WishlistFeignClient wishlistFeignClient;

	@Autowired
	public LocationAvailabilityService(SellerRepo sellerRepo, WishlistFeignClient wishlistFeignClient) {
		this.sellerRepo = sellerRepo;
		this.wishlistFeignClient = wishlistFeignClient;
	}

	//  Check if a specific product is available for the user's pincode
	public boolean checkAvailabilty(UserDto user, Product product) {
		List<Seller> sellers = sellerRepo.findAll();

		return sellers.stream()
				.filter(seller -> seller.getProductList().contains(product))
				.flatMap(seller -> seller.getAvailableLocations().stream())
				.map(Location::getPincode)
				.anyMatch(pin -> pin.equalsIgnoreCase(user.getPincode()));
	}

	//  Check which wishlist products are NOT available in user's location (using ID)
	public List<Product> getUnavailableWishlistItems(UserDto user) {
		// Step 1: Fetch wishlist by user ID from wishlist service
		List<Product> wishlistProducts = (List<Product>) wishlistFeignClient.getWishlistItems(user.getId());

		// Step 2: Get all sellers
		List<Seller> sellers = sellerRepo.findAll();

		// Step 3: Filter out products not available in user's pincode
		return wishlistProducts.stream()
				.filter(product ->
						sellers.stream()
								.filter(seller -> seller.getProductList().stream()
										.anyMatch(p -> p.getName().equalsIgnoreCase(product.getName())))
								.flatMap(seller -> seller.getAvailableLocations().stream())
								.map(Location::getPincode)
								.noneMatch(pin -> pin.equalsIgnoreCase(user.getPincode()))
				).toList();
	}

	//  Check availability by just pincode
	public boolean checkAvailabilty(String pinCode) {
		return sellerRepo.findAll().stream()
				.flatMap(i -> i.getAvailableLocations().stream())
				.anyMatch(loc -> loc.getPincode().equalsIgnoreCase(pinCode));
	}
}
