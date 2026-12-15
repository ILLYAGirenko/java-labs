package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.function.Executable;

/**
 * Tests for the SmartPhone class.
 */
class SmartPhoneTest {

    /** Constructor must throw an exception for an empty OS. */
    @Test
    void testConstructorException() {
        assertThrows(IllegalArgumentException.class, new Executable() {
            /** Creates a smartphone with an empty OS. */
            @Override
            public void execute() {
                new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022, "");
            }
        });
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