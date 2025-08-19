package com.tdit.feignclient;

import com.tdit.model.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@FeignClient(name ="AUTH-SERVICE" )
public interface RegistrationClient {


    @GetMapping("/user/{userId}")
    UserDto getUserById(@PathVariable("userId") Long userId);
}
