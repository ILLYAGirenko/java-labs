package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the PhoneFileManager class.
 */
class PhoneFileManagerTest {

    /** Temporary folder for test files. */
    @TempDir
    Path tempDir;

    /** Phones of all types and quantities must be the same after saving and loading. */
    @Test
    void testSaveAndLoad() {
        Store store = new Store("Test store");
        store.addNewPhone(new BasicPhone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023), 1);
        store.addNewPhone(new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.WHITE, 2022, "iOS"), 2);
        store.addNewPhone(new KeypadPhone("Nokia", "105", 4, 25.0, Color.BLUE, 2019, 17), 3);
        store.addNewPhone(new GamingPhone("Asus", "ROG 8", 256, 1099.0, Color.BLACK, 2024, "Android", 165), 4);
        store.addNewPhone(new RuggedPhone("Cat", "B40", 8, 150.0, Color.GREEN, 2022, 30, "IP68"), 5);
        String fileName = tempDir.resolve("phones.txt").toString();

        PhoneFileManager.save(store, fileName);
        Store loaded = new Store("Loaded store");
        PhoneFileManager.load(loaded, fileName);

        ArrayList<StoreItem> expected = store.getItems();
        ArrayList<StoreItem> actual = loaded.getItems();
        assertEquals(expected.size(), actual.size());
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(expected.get(i).getPhone(), actual.get(i).getPhone());
            assertEquals(expected.get(i).getQuantity(), actual.get(i).getQuantity());
        }
    }

    /** Wrong lines must be skipped and the correct line must be loaded. */
    @Test
    void testLoadBadLines() throws IOException {
        Path file = tempDir.resolve("bad.txt");
        Files.writeString(file, "BasicPhone;Samsung;A05;64;120.0;BLACK;2023;5\n"
                + "bad line\n"
                + "Tablet;a;b;1;1.0;BLACK;2020;5\n"
                + "BasicPhone;Samsung\n"
                + "BasicPhone;Samsung;A05;abc;120.0;BLACK;2023;5\n"
                + "BasicPhone;;A05;64;120.0;BLACK;2023;5\n"
                + "BasicPhone;Samsung;A05;64;120.0;PINK;2023;5\n"
                + "BasicPhone;Samsung;A05;64;120.0;BLACK;1990;5\n");
        Store store = new Store("Test store");

        PhoneFileManager.load(store, file.toString());

        assertEquals(1, store.getItems().size());
    }

    /** Missing file must give an empty store. */
    @Test
    void testLoadMissingFile() {
        Store store = new Store("Test store");

        PhoneFileManager.load(store, tempDir.resolve("none.txt").toString());

        assertTrue(store.getItems().isEmpty());
    }

    /** Equal lines must become one item with the total quantity. */
    @Test
    void testLoadSameLines() throws IOException {
        Path file = tempDir.resolve("same.txt");
        Files.writeString(file, "BasicPhone;Samsung;A05;64;120.0;BLACK;2023;5\n"
                + "BasicPhone;Samsung;A05;64;120.0;BLACK;2023;3\n");
        Store store = new Store("Test store");

        PhoneFileManager.load(store, file.toString());

        assertEquals(1, store.getItems().size());
        assertEquals(8, store.getItems().get(0).getQuantity());
    }

    /** Lines with a wrong or missing quantity must be skipped. */
    @Test
    void testLoadBadQuantity() throws IOException {
        Path file = tempDir.resolve("quantity.txt");
        Files.writeString(file, "BasicPhone;Samsung;A05;64;120.0;BLACK;2023;0\n"
                + "BasicPhone;Samsung;A05;64;120.0;BLACK;2023;abc\n"
                + "BasicPhone;Samsung;A05;64;120.0;BLACK;2023\n");
        Store store = new Store("Test store");

        PhoneFileManager.load(store, file.toString());

        assertTrue(store.getItems().isEmpty());
    }
}