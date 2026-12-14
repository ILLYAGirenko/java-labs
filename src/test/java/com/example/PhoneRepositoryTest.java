package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the PhoneRepository class.
 */
class PhoneRepositoryTest {

    /** Temporary folder for test files. */
    @TempDir
    Path tempDir;

    /** Missing config file must throw an exception. */
    @Test
    void testMissingConfig() {
        String path = tempDir.resolve("none.properties").toString();

        assertThrows(IOException.class, () -> new PhoneRepository(path));
    }

    /** Config without the url must throw an exception. */
    @Test
    void testWrongConfig() throws IOException {
        Path file = tempDir.resolve("wrong.properties");
        Files.writeString(file, "db.user=user\ndb.password=pass\n");

        assertThrows(IllegalArgumentException.class, () -> new PhoneRepository(file.toString()));
    }

    /** Save must return false if the database is not available. */
    @Test
    void testConnectionError() throws IOException {
        Path file = tempDir.resolve("db.properties");
        Files.writeString(file, "db.url=jdbc:postgresql://localhost:1/none\n"
                + "db.user=user\ndb.password=pass\n");
        PhoneRepository repository = new PhoneRepository(file.toString());

        assertFalse(repository.save(new Phone("Samsung", "A05", 64, 120.0, Color.BLACK, 2023)));
    }
}