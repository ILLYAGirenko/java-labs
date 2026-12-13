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

    /** Phones of all types must be the same after saving and loading. */
    @Test
    void testSaveAndLoad() {
        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(new Phone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023));
        phones.add(new SmartPhone("Apple", "iPhone 14", 128, 799.99, Color.WHITE, 2022, "iOS"));
        phones.add(new KeypadPhone("Nokia", "105", 4, 25.0, Color.BLUE, 2019, 17));
        phones.add(new GamingPhone("Asus", "ROG 8", 256, 1099.0, Color.BLACK, 2024, "Android", 165));
        phones.add(new RuggedPhone("Cat", "B40", 8, 150.0, Color.GREEN, 2022, 30, "IP68"));
        String fileName = tempDir.resolve("phones.txt").toString();

        PhoneFileManager.save(phones, fileName);
        ArrayList<Phone> loaded = PhoneFileManager.load(fileName);

        assertEquals(phones, loaded);
    }

    /** Wrong lines must be skipped and the correct line must be loaded. */
    @Test
    void testLoadBadLines() throws IOException {
        Path file = tempDir.resolve("bad.txt");
        Files.writeString(file, "Phone;Samsung;A05;64;120.0;BLACK;2023\n"
                + "bad line\n"
                + "Tablet;a;b;1;1.0;BLACK;2020\n"
                + "Phone;Samsung\n"
                + "Phone;Samsung;A05;abc;120.0;BLACK;2023\n"
                + "Phone;;A05;64;120.0;BLACK;2023\n"
                + "Phone;Samsung;A05;64;120.0;PINK;2023\n"
                + "Phone;Samsung;A05;64;120.0;BLACK;1990\n");

        ArrayList<Phone> loaded = PhoneFileManager.load(file.toString());

        assertEquals(1, loaded.size());
    }

    /** Missing file must give an empty list. */
    @Test
    void testLoadMissingFile() {
        ArrayList<Phone> loaded = PhoneFileManager.load(tempDir.resolve("none.txt").toString());

        assertTrue(loaded.isEmpty());
    }
}