package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Saves phones to a text file and loads them back.
 */
public class PhoneFileManager {

    /**
     * Writes all phones to the file, one phone per line.
     * If the file cannot be written, prints an error.
     *
     * @param phones   phones to save
     * @param fileName name of the file
     */
    public static void save(ArrayList<Phone> phones, String fileName) {
        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8)) {
            for (Phone phone : phones) {
                writer.write(phone.toFileString() + "\n");
            }
            System.out.println("Saved " + phones.size() + " phones to " + fileName);
        } catch (IOException e) {
            System.out.println("Error: cannot write file: " + e.getMessage());
        }
    }
}