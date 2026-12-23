package com.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.UUID;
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

    /** Sorting an empty store must give an empty list. */
    @Test
    void testSortEmpty() {
        Store store = new Store("Test store");

        assertTrue(store.getSortedItems().isEmpty());
    }

    /** Sorting one phone must keep it. */
    @Test
    void testSortOne() {
        Store store = new Store("Test store");
        store.addNewPhone(new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023), 1);

        assertEquals(1, store.getSortedItems().size());
    }

    /** Phones must be sorted by model and the store order must stay. */
    @Test
    void testSortSeveral() {
        Store store = createStore();

        ArrayList<StoreItem> sorted = store.getSortedItems();

        assertEquals("105", sorted.get(0).getPhone().getModel());
        assertEquals("A05", sorted.get(1).getPhone().getModel());
        assertEquals("iPhone 14", sorted.get(2).getPhone().getModel());
        assertEquals("A05", store.getItems().get(0).getPhone().getModel());
    }

    /** Model comparator must sort phones by model. */
    @Test
    void testSortByModel() {
        ArrayList<StoreItem> sorted = createStore().getSortedItems(Store.getModelComparator());

        assertEquals("105", sorted.get(0).getPhone().getModel());
        assertEquals("iPhone 14", sorted.get(2).getPhone().getModel());
    }

    /** Price comparator must put the cheapest phone first. */
    @Test
    void testSortByPrice() {
        Store store = createStore();
        store.addNewPhone(new BasicPhone("Alpha", "Z1", 64, 10.0, Color.BLACK, 2021), 1);

        ArrayList<StoreItem> sorted = store.getSortedItems(Store.getPriceComparator());

        assertEquals("Z1", sorted.get(0).getPhone().getModel());
        assertEquals("iPhone 14", sorted.get(3).getPhone().getModel());
    }

    /** Year comparator must put the newest phone first. */
    @Test
    void testSortByYear() {
        ArrayList<StoreItem> sorted = createStore().getSortedItems(Store.getYearComparator());

        assertEquals(2023, sorted.get(0).getPhone().getYear());
        assertEquals(2019, sorted.get(2).getPhone().getYear());
    }

    /** Sorting an empty store with a comparator must give an empty list. */
    @Test
    void testSortEmptyWithComparator() {
        Store store = new Store("Test store");

        assertTrue(store.getSortedItems(Store.getPriceComparator()).isEmpty());
    }

    /** Null comparator must throw an exception. */
    @Test
    void testSortNullComparator() {
        Store store = createStore();

        assertThrows(IllegalArgumentException.class, () -> store.getSortedItems(null));
    }

    /** Phones with the same price or year must keep the store order. */
    @Test
    void testSortSameValues() {
        Store store = createStore();
        store.addNewPhone(new BasicPhone("Alpha", "B1", 64, 120.0, Color.BLACK, 2023), 1);

        ArrayList<StoreItem> byPrice = store.getSortedItems(Store.getPriceComparator());
        ArrayList<StoreItem> byYear = store.getSortedItems(Store.getYearComparator());

        assertEquals("A05", byPrice.get(1).getPhone().getModel());
        assertEquals("B1", byPrice.get(2).getPhone().getModel());
        assertEquals("A05", byYear.get(0).getPhone().getModel());
        assertEquals("B1", byYear.get(1).getPhone().getModel());
    }
    /** Search by UUID must find the item. */
    @Test
    void testFindByUuid() {
        Store store = createStore();
        Phone phone = store.getItems().get(1).getPhone();

        StoreItem found = store.findByUuid(phone.getUuid().toString());

        assertNotNull(found);
        assertSame(phone, found.getPhone());
    }

    /** Unknown UUID must give null. */
    @Test
    void testFindByUuidNotFound() {
        Store store = createStore();

        assertNull(store.findByUuid(UUID.randomUUID().toString()));
    }

    /** Wrong UUID format must throw an exception. */
    @Test
    void testFindByUuidWrongFormat() {
        Store store = createStore();

        assertThrows(IllegalArgumentException.class, () -> store.findByUuid("abc"));
    }

    /** Update must change the data and keep the UUID and the quantity. */
    @Test
    void testUpdate() {
        Store store = createStore();
        Phone old = store.getItems().get(0).getPhone();
        UUID uuid = old.getUuid();
        Phone changed = old.copy();
        changed.setPrice(100.0);

        boolean result = store.update(old, changed);

        StoreItem item = store.getItems().get(0);
        assertTrue(result);
        assertEquals(3, store.getItems().size());
        assertEquals(100.0, item.getPhone().getPrice());
        assertEquals(uuid, item.getPhone().getUuid());
        assertEquals(10, item.getQuantity());
    }

    /** Update of a phone that is not in the store must throw an exception. */
    @Test
    void testUpdateNotFound() {
        Store store = createStore();
        Phone other = new BasicPhone("Alpha", "Z1", 64, 10.0, Color.BLACK, 2021);

        assertThrows(ObjectNotFoundException.class, () -> store.update(other, other.copy()));
        assertEquals(3, store.getItems().size());
    }


    /** Update that makes a phone equal to another one must throw an exception. */
    @Test
    void testUpdateDuplicate() {
        Store store = createStore();
        store.addNewPhone(new BasicPhone("Samsung", "A15", 128, 180.0, Color.BLUE, 2024), 1);
        Phone old = store.getItems().get(0).getPhone();
        Phone changed = new BasicPhone("Samsung", "A15", 128, 180.0, Color.BLUE, 2024);

        assertThrows(DuplicateObjectException.class, () -> store.update(old, changed));
        assertEquals("A05", store.getItems().get(0).getPhone().getModel());
    }

    /** Null parameters must throw an exception. */
    @Test
    void testUpdateNull() {
        Store store = createStore();

        assertThrows(IllegalArgumentException.class, () -> store.update(null, null));
    }

    /** Delete must remove the phone from the store. */
    @Test
    void testDelete() {
        Store store = createStore();
        Phone phone = store.getItems().get(1).getPhone();

        assertTrue(store.delete(phone));
        assertEquals(2, store.getItems().size());
        assertTrue(store.findByBrand("Apple").isEmpty());
    }

    /** Delete of a phone that is not in the store must throw an exception. */
    @Test
    void testDeleteNotFound() {
        Store store = createStore();
        Phone phone = new BasicPhone("Alpha", "Z1", 64, 10.0, Color.BLACK, 2021);

        assertThrows(ObjectNotFoundException.class, () -> store.delete(phone));
        assertEquals(3, store.getItems().size());
    }

    /** Delete in an empty store must throw an exception. */
    @Test
    void testDeleteEmpty() {
        Store store = new Store("Test store");
        Phone phone = new BasicPhone("Alpha", "Z1", 64, 10.0, Color.BLACK, 2021);

        assertThrows(ObjectNotFoundException.class, () -> store.delete(phone));
    }
}