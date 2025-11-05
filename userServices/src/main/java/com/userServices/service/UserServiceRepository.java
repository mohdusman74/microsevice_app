package com.userServices.service;

import java.util.List;

import com.userServices.entity.User;

public interface UserServiceRepository {

//	user  Opration 

//	create 
	User saveUser(User user);

// get all users
	List<User> getAllUser();

// get single users
	User getUser(int userId);

//	user delete
	int deleteUser(int id);

//user update  
	User updateUser(User user);
}
