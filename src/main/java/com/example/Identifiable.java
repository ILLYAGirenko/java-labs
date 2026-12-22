package com.example;

import java.util.UUID;

/**
 * Object with a unique identifier.
 */
public interface Identifiable {

    /** Returns the unique identifier of the object. */
    UUID getUuid();
}