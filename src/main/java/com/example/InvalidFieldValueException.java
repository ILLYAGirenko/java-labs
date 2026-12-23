package com.example;

/**
 * Thrown when a field gets a wrong value.
 */
public class InvalidFieldValueException extends IllegalArgumentException {

    /**
     * Creates the exception with a message.
     *
     * @param message description of the wrong value
     */
    public InvalidFieldValueException(String message) {
        super(message);
    }
}