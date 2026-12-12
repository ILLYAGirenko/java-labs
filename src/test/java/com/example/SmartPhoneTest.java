package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the SmartPhone class.
 */
class SmartPhoneTest {

    /** Constructor must throw an exception for an empty OS. */
    @Test
    void testConstructorException() {
        assertThrows(IllegalArgumentException.class,
                () -> new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022, ""));
    }

    /** Copy through the base type must stay a smartphone. */
    @Test
    void testCopy() {
        Phone phone = new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022, "iOS");
        Phone copy = phone.copy();

        assertEquals(phone, copy);
        assertNotSame(phone, copy);
    }
}