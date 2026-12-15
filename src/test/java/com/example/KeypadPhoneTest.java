package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.function.Executable;

/**
 * Tests for the KeypadPhone class.
 */
class KeypadPhoneTest {

    /** Setter must throw an exception for zero buttons. */
    @Test
    void testSetterException() {
        KeypadPhone phone = new KeypadPhone("Nokia", "105", 4, 25.0, Color.BLUE, 2019, 17);

        assertThrows(IllegalArgumentException.class, new Executable() {
            /** Sets zero buttons. */
            @Override
            public void execute() {
                phone.setButtonCount(0);
            }
        });
    }

    /** Base type reference must use toString of the derived class. */
    @Test
    void testToString() {
        Phone phone = new KeypadPhone("Nokia", "105", 4, 25.0, Color.BLUE, 2019, 17);

        assertTrue(phone.toString().startsWith("KeypadPhone"));
    }
}