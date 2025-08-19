package com.tdit.ClientApp;

import feign.RequestInterceptor;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients
public class FeignConfig {

    @Bean
    public RequestInterceptor internalServiceHeaderInterceptor() {
        return requestTemplate -> {
            requestTemplate.header("X-Service-Name", "LOCATION-AVAILABILITY-SERVICE");
        };
    }
}
