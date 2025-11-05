package com.ratingService.ratingService.service;

import com.ratingService.ratingService.entities.Rating;

import java.util.List;

public interface RatingService {

    Rating create(Rating rating);

    List<Rating> getRatings();

    List<Rating> getRatingByUserId(int userId);

    List<Rating> getRatingByHotelId(int hotelId);



}
