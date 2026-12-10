package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the PhoneStore class.
 */
class PhoneStoreTest {

    /** Adding null to the store must throw an exception. */
    @Test
    void testAddNullPhone() {
        PhoneStore store = new PhoneStore("Shop");

        assertThrows(IllegalArgumentException.class, () -> store.addPhone(null));
    }

    /** Store must contain a phone after adding it. */
    @Test
    void testAddPhone() {
        PhoneStore store = new PhoneStore("Shop");
        store.addPhone(new Phone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022));

        assertEquals(1, store.getSize());
    }
}