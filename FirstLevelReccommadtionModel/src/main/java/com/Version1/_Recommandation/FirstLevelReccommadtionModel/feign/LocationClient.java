package com.Version1._Recommandation.FirstLevelReccommadtionModel.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "LOCATION-AVAILABILITY-SERVICE")
public interface LocationClient {

    @GetMapping("/Serviceability/isServiceAvailable")
    String checkProductAvailability(@RequestParam("pin") Integer pin);

}
