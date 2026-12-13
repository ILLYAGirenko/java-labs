package com.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the search methods of the Main class.
 */
class MainTest {

    /** Creates a list of phones for the tests. */
    private ArrayList<Phone> createList() {
        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(new Phone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023));
        phones.add(new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.WHITE, 2022, "iOS"));
        phones.add(new KeypadPhone("Nokia", "105", 4, 25.0, Color.BLUE, 2019, 17));
        return phones;
    }

    /** Search by brand must ignore letter case. */
    @Test
    void testFindByBrand() {
        ArrayList<Phone> phones = createList();

        ArrayList<Phone> found = Main.findByBrand(phones, "apple");

        assertEquals(1, found.size());
        assertEquals(phones.get(1), found.get(0));
    }

    /** Both price limits must be included. */
    @Test
    void testFindByPriceRange() {
        ArrayList<Phone> found = Main.findByPriceRange(createList(), 25.0, 120.0);

        assertEquals(2, found.size());
    }

    /** Search without matches must give an empty list and keep the collection. */
    @Test
    void testFindNothing() {
        ArrayList<Phone> phones = createList();

        ArrayList<Phone> found = Main.findByColor(phones, Color.RED);

        assertTrue(found.isEmpty());
        assertEquals(createList(), phones);
    }
}