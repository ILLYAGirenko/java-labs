package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.function.Executable;

/**
 * Tests for the RuggedPhone class.
 */
class RuggedPhoneTest {

    /** Setter must throw an exception for an empty IP rating. */
    @Test
    void testSetterException() {
        RuggedPhone phone = new RuggedPhone("Cat", "B40", 8, 150.0, Color.GREEN, 2022, 30, "IP68");

        assertThrows(IllegalArgumentException.class, new Executable() {
            /** Sets an empty IP rating. */
            @Override
            public void execute() {
                phone.setIpRating("");
            }
        });
    }

    /** Base type reference must use toString of the derived class. */
    @Test
    void testToString() {
        Phone phone = new RuggedPhone("Cat", "B40", 8, 150.0, Color.GREEN, 2022, 30, "IP68");

        assertTrue(phone.toString().startsWith("RuggedPhone"));
    }
}