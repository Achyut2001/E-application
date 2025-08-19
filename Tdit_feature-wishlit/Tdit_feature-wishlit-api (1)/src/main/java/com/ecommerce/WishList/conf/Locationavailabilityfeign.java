package com.ecommerce.WishList.conf;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="LOCATION-AVAILABILITY-SERVICE")
public interface Locationavailabilityfeign {
    @GetMapping("/check/{userId}/{productId}")
    public ResponseEntity<String> checkProductAvailability(@PathVariable("userId") Integer userId,
                                                           @PathVariable("productId") Integer productId) ;

    @GetMapping("/check-by-pin/{pinCode}")
    public ResponseEntity<String> checkServiceAvailabilityByPin(@PathVariable("pinCode") String pinCode);
}
