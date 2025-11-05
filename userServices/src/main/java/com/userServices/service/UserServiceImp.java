package com.userServices.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.userServices.entity.Hotel;
import com.userServices.entity.Rating;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.userServices.entity.User;
import com.userServices.exceptions.ResourceNotFoundException;
import com.userServices.repository.UserRepository;

@Service
public class UserServiceImp implements UserServiceRepository {
    @Autowired
    UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;
    Logger logger = LoggerFactory.getLogger(UserServiceImp.class);

    @Override
    public User saveUser(User user) {

//		String rendumUserId = UUID.randomUUID().toString();
//		user.setUserId(user.getUserId());
        return userRepository.save(user);

    }

    @Override
    public List<User> getAllUser() {
        List<User> listUsers = userRepository.findAll();
        if (listUsers == null || listUsers.isEmpty()) {
            return new ArrayList<>();
        }
        List<User> listUsersFinal = new ArrayList<>();
        for (User user : listUsers) {
            ArrayList<Rating> arrayListObject = restTemplate.getForObject("http://localhost:8084/ratings/users/" + user.getUserId(), ArrayList.class);
            user.setRatings(arrayListObject);
            listUsersFinal.add(user);
        }
        return listUsersFinal;
    }

    @Override
    public User getUser(int userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("user with given id is not found on server !! :" + userId));

        ResponseEntity<List<Rating>> response = restTemplate.exchange(
                "http://localhost:8084/ratings/users/" + userId, HttpMethod.GET, null, new ParameterizedTypeReference<List<Rating>>() {}
        );
        List<Rating> ratingList = response.getBody();
        ratingList = ratingList.stream().map(rating -> {
            System.out.println("http://localhost:8082/hotels/" + rating.getHotelId());
            ResponseEntity<Hotel> forEntity =
                    restTemplate.getForEntity("http://localhost:8082/hotels/" + rating.getHotelId(), Hotel.class);
            Hotel hotel = forEntity.getBody();
            logger.info("Response status code : {}", forEntity.getStatusCode());
            rating.setHotel(hotel);
            return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratingList);
        logger.info("my logger " + ratingList);
        return user;
    }

    @Override
    public int deleteUser(int id) {
        boolean user = userRepository.existsById(id);

        if (user) {
            userRepository.deleteById(id);
        } else {
            return 0;
        }
//		System.out.println(user.getName());
        return 1;
    }

    @Override
    public User updateUser(User user) {
        return null;
    }

}
