package com.userservice.config;

import com.userservice.dto.WishListDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "WISHLIST-SERVICE")
public interface WishlistClient {

    @GetMapping("/wishlist/user/{userId}")
    ResponseEntity<List<WishListDTO>> getUserWishlist(
            @PathVariable("userId") Integer userId,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size);
}