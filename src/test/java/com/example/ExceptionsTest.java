package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the custom exceptions.
 */
class ExceptionsTest {

    /** Setter must throw InvalidFieldValueException for a negative price. */
    @Test
    void shouldThrowInvalidFieldValueExceptionForNegativePrice() {
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        InvalidFieldValueException e = assertThrows(InvalidFieldValueException.class,
                () -> phone.setPrice(-5.0));

        assertEquals("Price must be positive", e.getMessage());
        assertEquals(799.99, phone.getPrice());
    }

    /** Store must throw InvalidFieldValueException for zero quantity. */
    @Test
    void shouldThrowInvalidFieldValueExceptionForZeroQuantity() {
        Store store = new Store("Test store");
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertThrows(InvalidFieldValueException.class, () -> store.addNewPhone(phone, 0));
        assertTrue(store.getItems().isEmpty());
    }

    /** Delete must throw ObjectNotFoundException for a phone that is not in the store. */
    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingPhone() {
        Store store = new Store("Test store");
        Phone phone = new BasicPhone("Apple", "iPhone 14", 128, 799.99, Color.BLACK, 2022);

        assertThrows(ObjectNotFoundException.class, () -> store.delete(phone));
    }

    /** Update must throw DuplicateObjectException if another equal phone exists. */
    @Test
    void shouldThrowDuplicateObjectExceptionWhenUpdateCreatesDuplicate() {
        Store store = new Store("Test store");
        Phone first = new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023);
        Phone second = new BasicPhone("Samsung", "A15", 128, 180.0, Color.BLUE, 2024);
        store.addNewPhone(first, 1);
        store.addNewPhone(second, 1);

        assertThrows(DuplicateObjectException.class, () -> store.update(first, second.copy()));
    }
}