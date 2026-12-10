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
     * Runs the menu loop until the user chooses exit.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        String choice = "";
        while (!choice.equals("3")) {
            printMenu();
            choice = input("Your choice: ");
            if (choice.equals("1")) {
                createPhone();
            } else if (choice.equals("2")) {
                printPhones();
            } else if (!choice.equals("3")) {
                System.out.println("Error: choose 1, 2 or 3");
            }
        }
        System.out.println("Goodbye!");
    }

    /** Prints the menu. */
    private static void printMenu() {
        System.out.println();
        System.out.println("1. Create new phone");
        System.out.println("2. Show all phones");
        System.out.println("3. Exit");
    }

    /**
     * Reads phone data from the keyboard and adds a new phone to the list.
     * If the data is wrong, prints an error and returns to the menu.
     */
    private static void createPhone() {
        try {
            String brand = input("Brand: ");
            String model = input("Model: ");
            int memory = Integer.parseInt(input("Memory (GB): "));
            double price = Double.parseDouble(input("Price: "));
            Color color = inputColor();
            int year = Integer.parseInt(input("Year: "));

            phones.add(new Phone(brand, model, memory, price, color, year));
            System.out.println("Phone added");
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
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

    /** Prints all phones from the list. */
    private static void printPhones() {
        if (phones.size() == 0) {
            System.out.println("The list is empty");
        } else {
            for (int i = 0; i < phones.size(); i++) {
                System.out.println((i + 1) + ". " + phones.get(i));
            }
        }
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