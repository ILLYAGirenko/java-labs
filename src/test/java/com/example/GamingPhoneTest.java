package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.function.Executable;

/**
 * Tests for the GamingPhone class.
 */
class GamingPhoneTest {

    /** Constructor must throw an exception for zero refresh rate. */
    @Test
    void testConstructorException() {
        assertThrows(IllegalArgumentException.class, new Executable() {
            /** Creates a gaming phone with zero refresh rate. */
            @Override
            public void execute() {
                new GamingPhone("Asus", "ROG 8", 256, 1099.0, Color.BLACK, 2024, "Android", 0);
            }
        });
    }

    /** Copy through the base type must stay a gaming phone. */
    @Test
    void testCopy() {
        Phone phone = new GamingPhone("Asus", "ROG 8", 256, 1099.0, Color.BLACK, 2024, "Android", 165);
        Phone copy = phone.copy();

        assertEquals(phone, copy);
        assertNotSame(phone, copy);
        assertTrue(copy instanceof GamingPhone);
    }
}