package com.example.SpringBootGlobalExceptionHandler.exception;

public class ResourceNotFoundException extends RuntimeException{
	public ResourceNotFoundException(String message) {
		super(message);
		}

}
