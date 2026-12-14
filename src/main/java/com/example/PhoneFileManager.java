package com.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Saves the phones of a store to a text file and loads them back.
 */
public class PhoneFileManager {

    /**
     * Writes all store items to the file, one item per line.
     * The quantity is the last field of the line.
     * If the file cannot be written, prints an error.
     *
     * @param store    store to save
     * @param fileName name of the file
     */
    public static void save(Store store, String fileName) {
        ArrayList<StoreItem> items = store.getItems();
        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8)) {
            for (StoreItem item : items) {
                writer.write(item.getPhone().toFileString() + ";" + item.getQuantity() + "\n");
            }
            System.out.println("Saved " + items.size() + " phones to " + fileName);
        } catch (IOException e) {
            System.out.println("Error: cannot write file: " + e.getMessage());
        }
    }

    /**
     * Reads phones from the file and adds them to the store.
     * Wrong lines are skipped with a message.
     *
     * @param store    store to fill
     * @param fileName name of the file
     */
    public static void load(Store store, String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("File " + fileName + " not found, starting with an empty store");
        } else {
            try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
                String line = reader.readLine();
                int lineNumber = 1;
                while (line != null) {
                    if (!line.isEmpty()) {
                        try {
                            addLine(store, line);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Line " + lineNumber + " skipped: " + e.getMessage());
                        }
                    }
                    line = reader.readLine();
                    lineNumber++;
                }
            } catch (IOException e) {
                System.out.println("Error: cannot read file: " + e.getMessage());
            }
        }
    }

    /**
     * Creates a phone from one line of the file and adds it to the store.
     *
     * @param store store to fill
     * @param line  line with fields separated by semicolons
     * @throws IllegalArgumentException if the type is unknown, the number of fields is wrong
     *                                  or any value is invalid
     */
    private static void addLine(Store store, String line) {
        String[] p = line.split(";", -1);
        int fieldCount = getFieldCount(p[0]);
        if (fieldCount == 0) {
            throw new IllegalArgumentException("unknown type '" + p[0] + "'");
        }
        if (p.length != fieldCount + 1) {
            throw new IllegalArgumentException("wrong number of fields for " + p[0]);
        }
        try {
            Phone phone = parsePhone(p);
            int quantity = Integer.parseInt(p[fieldCount]);
            store.addNewPhone(phone, quantity);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("a number was expected");
        }
    }

    /**
     * Creates a phone of the needed type from the fields.
     *
     * @param p fields of one line
     * @return created phone
     * @throws IllegalArgumentException if any value is invalid
     */
    private static Phone parsePhone(String[] p) {
        int memory = Integer.parseInt(p[3]);
        double price = Double.parseDouble(p[4]);
        Color color = Color.valueOf(p[5]);
        int year = Integer.parseInt(p[6]);
        Phone phone;
        if (p[0].equals("SmartPhone")) {
            phone = new SmartPhone(p[1], p[2], memory, price, color, year, p[7]);
        } else if (p[0].equals("KeypadPhone")) {
            phone = new KeypadPhone(p[1], p[2], memory, price, color, year, Integer.parseInt(p[7]));
        } else if (p[0].equals("GamingPhone")) {
            phone = new GamingPhone(p[1], p[2], memory, price, color, year, p[7], Integer.parseInt(p[8]));
        } else if (p[0].equals("RuggedPhone")) {
            phone = new RuggedPhone(p[1], p[2], memory, price, color, year, Integer.parseInt(p[7]), p[8]);
        } else {
            phone = new BasicPhone(p[1], p[2], memory, price, color, year);
        }
        return phone;
    }

    /** Returns the number of phone fields for the type, or 0 if the type is unknown. */
    private static int getFieldCount(String type) {
        int count = 0;
        if (type.equals("BasicPhone")) {
            count = 7;
        } else if (type.equals("SmartPhone") || type.equals("KeypadPhone")) {
            count = 8;
        } else if (type.equals("GamingPhone") || type.equals("RuggedPhone")) {
            count = 9;
        }
        return count;
    }
}