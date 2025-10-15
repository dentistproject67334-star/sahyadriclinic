package com.project.dentistdemo.exception;

public class ResourceNotFoundException extends RuntimeException{
public ResourceNotFoundException(String message) {
	super(message);
}
}
