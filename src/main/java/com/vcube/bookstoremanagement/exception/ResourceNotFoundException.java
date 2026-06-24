package com.vcube.bookstoremanagement.exception;

public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String message) {
        super(message);
//         This exception is used when data not found in database.
    }
}
