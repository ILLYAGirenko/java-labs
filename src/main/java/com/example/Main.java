package com.example;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Console driver with a menu for working with phones.
 */
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Phone> phones = new ArrayList<>();
    private static final String FILE_NAME = "input.txt";

    /**
     * Prints the header, loads phones from the file, runs the menu loop
     * and saves phones to the file when the user chooses exit.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        printHeader();
        phones = PhoneFileManager.load(FILE_NAME);
        String choice = "";
        while (!choice.equals("4")) {
            printMenu();
            choice = input("Your choice: ");
            if (choice.equals("1")) {
                searchPhones();
            } else if (choice.equals("2")) {
                createPhone();
            } else if (choice.equals("3")) {
                printPhones();
            } else if (!choice.equals("4")) {
                System.out.println("Error: choose a number from 1 to 4");
            }
        }
        PhoneFileManager.save(phones, FILE_NAME);
        System.out.println("Goodbye!");
    }

    /** Prints the program header. */
    private static void printHeader() {
        System.out.println("=================================");
        System.out.println(" Phone Manager");
        System.out.println(" Practical work 10");
        System.out.println(" Author: Illia Hyrenko");
        System.out.println("=================================");
    }

    /** Prints the main menu. */
    private static void printMenu() {
        System.out.println();
        System.out.println("1. Search phone");
        System.out.println("2. Create new phone");
        System.out.println("3. Show all phones");
        System.out.println("4. Exit");
    }

    /** Prints the search menu. */
    private static void printSearchMenu() {
        System.out.println();
        System.out.println("1. Search by brand");
        System.out.println("2. Search by price range");
        System.out.println("3. Search by color");
        System.out.println("0. Back to main menu");
    }

    /** Asks for the search criterion and shows the result. */
    private static void searchPhones() {
        printSearchMenu();
        String choice = input("Search by: ");
        try {
            if (choice.equals("1")) {
                printResults(findByBrand(phones, input("Brand: ")));
            } else if (choice.equals("2")) {
                double min = Double.parseDouble(input("Min price: "));
                double max = Double.parseDouble(input("Max price: "));
                printResults(findByPriceRange(phones, min, max));
            } else if (choice.equals("3")) {
                printResults(findByColor(phones, inputColor()));
            } else if (!choice.equals("0")) {
                System.out.println("Error: choose a number from 0 to 3");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Finds phones with the given brand, letter case is ignored.
     *
     * @param list  phones to search in
     * @param brand brand to find
     * @return new list with found phones, empty if there are none
     */
    static ArrayList<Phone> findByBrand(ArrayList<Phone> list, String brand) {
        ArrayList<Phone> found = new ArrayList<>();
        for (Phone phone : list) {
            if (phone.getBrand().equalsIgnoreCase(brand)) {
                found.add(phone);
            }
        }
        return found;
    }

    /**
     * Finds phones with a price from min to max inclusive.
     *
     * @param list phones to search in
     * @param min  minimum price
     * @param max  maximum price
     * @return new list with found phones, empty if there are none
     * @throws IllegalArgumentException if min is negative or greater than max
     */
    static ArrayList<Phone> findByPriceRange(ArrayList<Phone> list, double min, double max) {
        if (min < 0 || min > max) {
            throw new IllegalArgumentException("Wrong price range");
        }
        ArrayList<Phone> found = new ArrayList<>();
        for (Phone phone : list) {
            if (phone.getPrice() >= min && phone.getPrice() <= max) {
                found.add(phone);
            }
        }
        return found;
    }

    /**
     * Finds phones with the given color.
     *
     * @param list  phones to search in
     * @param color color to find
     * @return new list with found phones, empty if there are none
     */
    static ArrayList<Phone> findByColor(ArrayList<Phone> list, Color color) {
        ArrayList<Phone> found = new ArrayList<>();
        for (Phone phone : list) {
            if (phone.getColor() == color) {
                found.add(phone);
            }
        }
        return found;
    }

    /** Prints the menu with phone types. */
    private static void printTypeMenu() {
        System.out.println();
        System.out.println("1. Phone");
        System.out.println("2. Smartphone");
        System.out.println("3. Keypad phone");
        System.out.println("4. Gaming phone");
        System.out.println("5. Rugged phone");
        System.out.println("0. Back to main menu");
    }

    /**
     * Asks for the phone type and creates the phone.
     * The user can return to the main menu without creating anything.
     */
    private static void createPhone() {
        printTypeMenu();
        String type = input("Phone type: ");
        if (type.equals("0")) {
            System.out.println("Creation cancelled");
        } else if (type.equals("1") || type.equals("2") || type.equals("3")
                || type.equals("4") || type.equals("5")) {
            addPhone(type);
        } else {
            System.out.println("Error: choose a number from 0 to 5");
        }
    }

    /**
     * Reads data from the keyboard and adds a new object to the list.
     * If the data is wrong, prints an error and returns to the menu.
     *
     * @param type menu item: 1 - phone, 2 - smartphone, 3 - keypad phone,
     *             4 - gaming phone, 5 - rugged phone
     */
    private static void addPhone(String type) {
        try {
            String brand = input("Brand: ");
            String model = input("Model: ");
            int memory = Integer.parseInt(input("Memory (GB): "));
            double price = Double.parseDouble(input("Price: "));
            Color color = inputColor();
            int year = Integer.parseInt(input("Year: "));

            if (type.equals("2")) {
                String os = input("Operating system: ");
                phones.add(new SmartPhone(brand, model, memory, price, color, year, os));
            } else if (type.equals("3")) {
                int buttonCount = Integer.parseInt(input("Number of buttons: "));
                phones.add(new KeypadPhone(brand, model, memory, price, color, year, buttonCount));
            } else if (type.equals("4")) {
                String os = input("Operating system: ");
                int refreshRate = Integer.parseInt(input("Refresh rate (Hz): "));
                phones.add(new GamingPhone(brand, model, memory, price, color, year, os, refreshRate));
            } else if (type.equals("5")) {
                int buttonCount = Integer.parseInt(input("Number of buttons: "));
                String ipRating = input("IP rating: ");
                phones.add(new RuggedPhone(brand, model, memory, price, color, year, buttonCount, ipRating));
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

    /** Prints all phones from the list using the base type. */
    private static void printPhones() {
        if (phones.isEmpty()) {
            System.out.println("The list is empty");
        } else {
            printList(phones);
        }
    }

    /** Prints the search result. */
    private static void printResults(ArrayList<Phone> found) {
        if (found.isEmpty()) {
            System.out.println("No phones found");
        } else {
            System.out.println("Phones found: " + found.size());
            printList(found);
        }
    }

    /** Prints numbered phones. */
    private static void printList(ArrayList<Phone> list) {
        int number = 1;
        for (Phone phone : list) {
            System.out.println(number + ". " + phone);
            number++;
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
     * Reads a line from the keyboard and asks again while the line is empty
     * or contains a semicolon.
     *
     * @param text text shown to the user
     * @return the entered correct line
     */
    private static String input(String text) {
        String line = "";
        while (line.isEmpty()) {
            System.out.print(text);
            line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Error: input must not be empty");
            } else if (line.contains(";")) {
                System.out.println("Error: character ';' is not allowed");
                line = "";
            }
        }
        return line;
    }
}