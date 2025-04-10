package com.address_service.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddressController {

    @GetMapping("/address")
    ResponseEntity<String> getMyAddress(){
        return ResponseEntity.ok("my address is rampur");
    }
}
