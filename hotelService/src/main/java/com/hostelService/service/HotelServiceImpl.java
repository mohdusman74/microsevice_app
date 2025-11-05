package com.hostelService.service;

import com.hostelService.entity.Hotel;
import com.hostelService.exceptions.ResourceNotFoundException;
import com.hostelService.repositories.HotelRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.List;
import java.util.Optional;

@Service
public class HotelServiceImpl implements HotelService {
@Autowired
private HotelRepository hotelRepository;
    @Override
    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotel() {
        return  hotelRepository.findAll();
    }

    @Override
    public Hotel getHotel(int hotelId) {
        return hotelRepository.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("hotel with given id not found..."));
    }

    @Override
    public boolean deleteHotel(int id) {
        boolean boolUser= hotelRepository.existsById(id);
        if(boolUser) {
            hotelRepository.deleteById(id);
            return true;
        }else{
            return false;
        }

    }
    @Override
    public Hotel updateHotel(Hotel hotel) {
        return null;
    }
}
