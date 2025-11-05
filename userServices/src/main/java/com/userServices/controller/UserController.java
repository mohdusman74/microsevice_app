package com.userServices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userServices.entity.User;
import com.userServices.service.UserServiceImp;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserServiceImp userServiceImp;

	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {
		User user1 = this.userServiceImp.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user1);
	}

	// singal user get
	@GetMapping("/{userId}")
	public ResponseEntity<User> getSingalUser(@PathVariable int userId) {
		User user1 = userServiceImp.getUser(userId);

		return ResponseEntity.ok(user1);
	}

	// all user get
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
		List<User> allUser = userServiceImp.getAllUser();
		return ResponseEntity.ok(allUser);
	}
	@DeleteMapping("/{userId}")
	public ResponseEntity deleteUsers(@PathVariable int userId) {
		int user = userServiceImp.deleteUser(userId);
		if(user==0){
			return ResponseEntity.ok("User record with this id : "+userId+" not exist....");
		}
		return ResponseEntity.ok("User record with this id : "+userId+" Deleted....");
	}

}
