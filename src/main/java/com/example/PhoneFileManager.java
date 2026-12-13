package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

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

    /**
     * Reads phones from the file. Wrong lines are skipped with a message.
     * If the file does not exist, returns an empty list.
     *
     * @param fileName name of the file
     * @return list of loaded phones
     */
    public static ArrayList<Phone> load(String fileName) {
        ArrayList<Phone> phones = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("File " + fileName + " not found, starting with an empty list");
        } else {
            try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
                String line = reader.readLine();
                int lineNumber = 1;
                while (line != null) {
                    if (!line.isEmpty()) {
                        try {
                            phones.add(parsePhone(line));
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
        return phones;
    }

    /**
     * Creates a phone from one line of the file.
     *
     * @param line line with fields separated by semicolons
     * @return created phone
     * @throws IllegalArgumentException if the type is unknown, the number of fields is wrong
     *                                  or any value is invalid
     */
    private static Phone parsePhone(String line) {
        String[] p = line.split(";", -1);
        int expected = getFieldCount(p[0]);
        if (expected == 0) {
            throw new IllegalArgumentException("unknown type '" + p[0] + "'");
        }
        if (p.length != expected) {
            throw new IllegalArgumentException("wrong number of fields for " + p[0]);
        }
        try {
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
                phone = new GamingPhone(p[1], p[2], memory, price, color, year, p[7],
                        Integer.parseInt(p[8]));
            } else if (p[0].equals("RuggedPhone")) {
                phone = new RuggedPhone(p[1], p[2], memory, price, color, year,
                        Integer.parseInt(p[7]), p[8]);
            } else {
                phone = new Phone(p[1], p[2], memory, price, color, year);
            }
            return phone;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("a number was expected");
        }
    }

    /** Returns the number of fields in a line for the type, or 0 if the type is unknown. */
    private static int getFieldCount(String type) {
        int count = 0;
        if (type.equals("Phone")) {
            count = 7;
        } else if (type.equals("SmartPhone") || type.equals("KeypadPhone")) {
            count = 8;
        } else if (type.equals("GamingPhone") || type.equals("RuggedPhone")) {
            count = 9;
        }
        return count;
    }
}