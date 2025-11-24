package com.example.taskmanager.exception;

/**
 * Custom Exception for Resource Not Found scenarios
 *
 * Similar to NotFoundException in NestJS
 * Thrown when a requested resource doesn't exist in the database
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super(String.format("%s not found with id: %d", resourceName, id));
    }
}
