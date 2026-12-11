package com.example;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Console driver with a menu for working with phones.
 */
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Phone> phones = new ArrayList<>();

    /**
     * Prints the header and runs the menu loop until the user chooses exit.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        printHeader();
        String choice = "";
        while (!choice.equals("6")) {
            printMenu();
            choice = input("Your choice: ");
            if (choice.equals("1") || choice.equals("2") || choice.equals("3")) {
                createPhone(choice);
            } else if (choice.equals("4")) {
                printPhones();
            } else if (choice.equals("5")) {
                copyPhone();
            } else if (!choice.equals("6")) {
                System.out.println("Error: choose a number from 1 to 6");
            }
        }
        System.out.println("Goodbye!");
    }

    /** Prints the program header. */
    private static void printHeader() {
        System.out.println("=================================");
        System.out.println(" Phone Manager");
        System.out.println(" Practical work 7");
        System.out.println(" Author: Illia Hyrenko");
        System.out.println("=================================");
    }

    /** Prints the menu. */
    private static void printMenu() {
        System.out.println();
        System.out.println("1. Create new phone");
        System.out.println("2. Create new smartphone");
        System.out.println("3. Create new keypad phone");
        System.out.println("4. Show all phones");
        System.out.println("5. Copy phone");
        System.out.println("6. Exit");
    }

    /**
     * Reads data from the keyboard and adds a new object to the list.
     * If the data is wrong, prints an error and returns to the menu.
     *
     * @param choice menu item: 1 - phone, 2 - smartphone, 3 - keypad phone
     */
    private static void createPhone(String choice) {
        try {
            String brand = input("Brand: ");
            String model = input("Model: ");
            int memory = Integer.parseInt(input("Memory (GB): "));
            double price = Double.parseDouble(input("Price: "));
            Color color = inputColor();
            int year = Integer.parseInt(input("Year: "));

            if (choice.equals("2")) {
                String os = input("Operating system: ");
                phones.add(new SmartPhone(brand, model, memory, price, color, year, os));
            } else if (choice.equals("3")) {
                int buttonCount = Integer.parseInt(input("Number of buttons: "));
                phones.add(new KeypadPhone(brand, model, memory, price, color, year, buttonCount));
            } else {
                phones.add(new Phone(brand, model, memory, price, color, year));
            }
            System.out.println("Phone added");
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Asks for a phone number, makes a copy of this phone and adds it to the list.
     */
    private static void copyPhone() {
        if (phones.isEmpty()) {
            System.out.println("The list is empty");
            return;
        }
        printPhones();
        try {
            int number = Integer.parseInt(input("Number of the phone to copy: "));
            if (number < 1 || number > phones.size()) {
                throw new IllegalArgumentException("Phone number is out of range");
            }
            phones.add(phones.get(number - 1).copy());
            System.out.println("Copy added");
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Prints all phones from the list using the base type. */
    private static void printPhones() {
        if (phones.isEmpty()) {
            System.out.println("The list is empty");
        } else {
            int number = 1;
            for (Phone phone : phones) {
                System.out.println(number + ". " + phone);
                number++;
            }
        }
    }

    /**
     * Shows the list of colors and reads the chosen number.
     *
     * @return chosen color
     */
    private static Color inputColor() {
        Color[] colors = Color.values();
        for (int i = 0; i < colors.length; i++) {
            System.out.println((i + 1) + " - " + colors[i]);
        }
        int n = Integer.parseInt(input("Color number: "));
        if (n < 1 || n > colors.length) {
            throw new IllegalArgumentException("Color number is out of range");
        }
        return colors[n - 1];
    }

    /**
     * Reads a line from the keyboard and asks again while the line is empty.
     *
     * @param text text shown to the user
     * @return the entered non-empty line
     */
    private static String input(String text) {
        String line = "";
        while (line.isEmpty()) {
            System.out.print(text);
            line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Error: input must not be empty");
            }
        }
        return line;
    }
}