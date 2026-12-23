package com.example;

/**
 * Thrown when the collection would get two equal objects.
 */
public class DuplicateObjectException extends IllegalArgumentException {

    /**
     * Creates the exception with a message.
     *
     * @param message description of the duplicate
     */
    public DuplicateObjectException(String message) {
        super(message);
    }
}