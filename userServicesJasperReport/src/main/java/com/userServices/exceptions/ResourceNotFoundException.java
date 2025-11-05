package com.userServices.exceptions;

public class ResourceNotFoundException extends RuntimeException {

//	extra properties that you want to mange
	public ResourceNotFoundException() {
		super("Resourse Not found on server");
	}

	public ResourceNotFoundException(String message) {
		super(message);
	}
}
