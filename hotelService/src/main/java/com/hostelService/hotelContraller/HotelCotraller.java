package com.hostelService.hotelContraller;

import com.hostelService.entity.Hotel;
import com.hostelService.service.HotelService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelCotraller {
    @Autowired
    private HotelService hotelService;
    private int hotelId;

    @PostMapping
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.saveHotel(hotel));
    }
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotel(@PathVariable int hotelId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.getHotel(hotelId));
    }
    @GetMapping
    public ResponseEntity<List<Hotel>> getHotels() {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.getAllHotel());
    }
    @DeleteMapping("/{hotelId}")
    public ResponseEntity deleteHotel(@PathVariable int hotelId) {
        boolean user= hotelService.deleteHotel(hotelId);
        if(user) {
            return ResponseEntity.status(HttpStatus.CREATED).body("hotel whit "+ hotelId+" id deleted.....");
        }else{
            return ResponseEntity.status(HttpStatus.CREATED).body("hotel id "+ hotelId+" not exsit .....");
        }
    }
    @PutMapping
    public ResponseEntity updateHotel(@RequestBody Hotel hotel) {
        return ResponseEntity.status(HttpStatus.CREATED).body("update not duild...........");
    }
}
