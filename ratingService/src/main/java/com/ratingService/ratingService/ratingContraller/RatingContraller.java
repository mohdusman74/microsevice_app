package com.ratingService.ratingService.ratingContraller;

import com.ratingService.ratingService.entities.Rating;
import com.ratingService.ratingService.service.RatingService;
import com.ratingService.ratingService.service.RatingserviceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingContraller {
	@Autowired
	RatingService ratingservice;

	// create Rating
	@PostMapping
	public ResponseEntity<Rating> createRatings(@RequestBody Rating rating) {
		Rating rating1 = ratingservice.create(rating);
		return ResponseEntity.status(HttpStatus.CREATED).body(rating1);
	}

   //get All
	@GetMapping
	public ResponseEntity<List<Rating>> getRatings() {
		return ResponseEntity.status(HttpStatus.CREATED).body(ratingservice.getRatings());
	}

	// get All users Rating
	@GetMapping("/users/{userId}")
	public ResponseEntity<List<Rating>> getRatingByUserId(@PathVariable int userId) {
		return ResponseEntity.status(HttpStatus.CREATED).body(ratingservice.getRatingByUserId(userId));
	}

	// get All hotels Rating
	@GetMapping("/hotels/{hotelId}")
	public ResponseEntity<List<Rating>> getRatingByHotelId(@PathVariable int hotelId) {
		return ResponseEntity.status(HttpStatus.CREATED).body(ratingservice.getRatingByHotelId(hotelId));
	}

}
