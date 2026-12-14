package com.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the Store class.
 */
class StoreTest {

    /** Creates a store with three phones for the tests. */
    private Store createStore() {
        Store store = new Store("Test store");
        store.addNewPhone(new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023), 10);
        store.addNewPhone(new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.WHITE, 2022, "iOS"), 5);
        store.addNewPhone(new KeypadPhone("Nokia", "105", 4, 25.0, Color.BLUE, 2019, 17), 20);
        return store;
    }

    /** New phone must become a new item. */
    @Test
    void testAddNewPhone() {
        Store store = createStore();

        boolean isNew = store.addNewPhone(new BasicPhone("Samsung", "A15", 128, 180.0, Color.BLUE, 2024), 2);

        assertTrue(isNew);
        assertEquals(4, store.getItems().size());
    }

    /** Existing phone must only change the quantity. */
    @Test
    void testAddExistingPhone() {
        Store store = createStore();

        boolean isNew = store.addNewPhone(new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023), 3);

        assertFalse(isNew);
        assertEquals(3, store.getItems().size());
        assertEquals(13, store.getItems().get(0).getQuantity());
    }

    /** Wrong quantity must throw an exception and change nothing. */
    @Test
    void testAddException() {
        Store store = createStore();
        Phone phone = new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023);

        assertThrows(IllegalArgumentException.class, () -> store.addNewPhone(phone, -1));
        assertEquals(10, store.getItems().get(0).getQuantity());
    }

    /** Search by brand must ignore letter case. */
    @Test
    void testFindByBrand() {
        ArrayList<StoreItem> found = createStore().findByBrand("apple");
        assertEquals(1, found.size());
        assertEquals("Apple", found.get(0).getPhone().getBrand());
    }

    /** Both price limits must be included. */
    @Test
    void testFindByPriceRange() {
        ArrayList<StoreItem> found = createStore().findByPriceRange(25.0, 120.0);

        assertEquals(2, found.size());
    }

    /** Search without matches must give an empty list and keep the store. */
    @Test
    void testFindNothing() {
        Store store = createStore();

        ArrayList<StoreItem> found = store.findByColor(Color.RED);
        assertTrue(found.isEmpty());
        assertEquals(3, store.getItems().size());
    }
}