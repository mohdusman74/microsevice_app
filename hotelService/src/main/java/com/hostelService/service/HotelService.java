package com.hostelService.service;

import com.hostelService.entity.Hotel;

import java.util.List;

public interface HotelService {
    //	Hotel  Opration

    //	create
    Hotel saveHotel(Hotel hotel);

    // get all Hotels
    List<Hotel> getAllHotel();

    // get single Hotels
    Hotel getHotel(int HotelId);

    //	user delete
    boolean deleteHotel(int id);

    //user update
    Hotel updateHotel(Hotel hotel);
}
