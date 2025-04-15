package com.address_service.controllers;

import com.address_service.dto.ResposneDto;
import com.address_service.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddressController {

    @Autowired
    AddressService addressService;

    @GetMapping("/address")
    ResponseEntity<String> getMyAddress() {
        return ResponseEntity.ok("my address is rampur");
    }

    @GetMapping("/addressApi")
    ResponseEntity<ResposneDto> getMyAddress12(@PathVariable int id) {
        ResposneDto resposneDto = addressService.addressById(id);
        return ResponseEntity.ok(resposneDto);
    }
}
