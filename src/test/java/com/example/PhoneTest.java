package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the common logic of the Phone class.
 */
class PhoneTest {

    /** Setter must throw an exception for negative memory. */
    @Test
    void testSetterException() {
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertThrows(IllegalArgumentException.class, () -> phone.setMemory(-1));
    }

    /** Constructor must throw an exception for wrong data. */
    @Test
    void testConstructorException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BasicPhone("", "iPhone 14", -5, 0.0, null, 1990));
    }

    /** Setter must save a correct value. */
    @Test
    void testSetPrice() {
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);
        phone.setPrice(500.0);

        assertEquals(500.0, phone.getPrice());
    }

    /** Copy must be equal to the original but be another object. */
    @Test
    void testCopy() {
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);
        Phone copy = phone.copy();

        assertEquals(phone, copy);
        assertNotSame(phone, copy);
    }

    /** Phones must be compared by model. */
    @Test
    void testCompareTo() {
        Phone first = new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023);
        Phone second = new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.WHITE, 2022, "iOS");

        assertTrue(first.compareTo(second) < 0);
        assertTrue(second.compareTo(first) > 0);
    }

    /** Phones with the same model must be compared by brand. */
    @Test
    void testCompareSameModel() {
        Phone first = new BasicPhone("Alpha", "X1", 64, 120.0, Color.BLACK, 2023);
        Phone second = new BasicPhone("Beta", "x1", 64, 120.0, Color.BLACK, 2023);

        assertTrue(first.compareTo(second) < 0);
    }

    /** New phone must get a UUID that is shown in toString. */
    @Test
    void testUuidCreated() {
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertNotNull(phone.getUuid());
        assertTrue(phone.toString().contains(phone.getUuid().toString()));
    }

    /** Equal phones must still have different UUIDs. */
    @Test
    void testUuidUnique() {
        Phone first = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);
        Phone second = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertEquals(first, second);
        assertNotEquals(first.getUuid(), second.getUuid());
    }

    /** Copy must have its own UUID. */
    @Test
    void testCopyUuid() {
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);
        Phone copy = phone.copy();

        assertNotEquals(phone.getUuid(), copy.getUuid());
    }
}