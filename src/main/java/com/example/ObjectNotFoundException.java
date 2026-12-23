package com.example;

/**
 * Thrown when an object is not found in the collection.
 */
public class ObjectNotFoundException extends RuntimeException {

    /**
     * Creates the exception with a message.
     *
     * @param message description of what was not found
     */
    public ObjectNotFoundException(String message) {
        super(message);
    }
}