package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the Phone class.
 */
class PhoneTest {

    /** Setter must throw an exception for negative memory. */
    @Test
    void testSetterException() {
        Phone phone = new Phone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertThrows(IllegalArgumentException.class, () -> phone.setMemory(-1));
    }

    /** Constructor must throw an exception for wrong data. */
    @Test
    void testConstructorException() {
        assertThrows(IllegalArgumentException.class, () -> new Phone("", "iPhone 14", -5, 0.0, null, 1990));
    }

    /** Setter must save a correct value. */
    @Test
    void testSetPrice() {
        Phone phone = new Phone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);
        phone.setPrice(500.0);

        assertEquals(500.0, phone.getPrice());
    }

    /** Copy must be equal to the original but be another object. */
    @Test
    void testCopyConstructor() {
        Phone phone = new Phone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);
        Phone copy = new Phone(phone);

        assertEquals(phone, copy);
        assertNotSame(phone, copy);
    }

    /** Static counter must grow after creating a phone. */
    @Test
    void testStaticCounter() {
        int before = Phone.getCount();
        new Phone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertEquals(before + 1, Phone.getCount());
    }
}