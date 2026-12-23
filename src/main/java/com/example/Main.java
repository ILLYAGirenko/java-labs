package com.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Console driver with a menu for working with the phone store.
 */
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static Store store = new Store("Phone Store");
    private static final String FILE_NAME = "input.txt";

    /**
     * Prints the header, loads phones from the file, runs the menu loop
     * and saves phones to the file when the user chooses exit.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        printHeader();
        PhoneFileManager.load(store, FILE_NAME);
        String choice = "";
        while (!choice.equals("7")) {
            printMenu();
            choice = input("Your choice: ");
            if (choice.equals("1")) {
                searchPhones();
            } else if (choice.equals("2")) {
                createPhone();
            } else if (choice.equals("3")) {
                modifyPhone();
            } else if (choice.equals("4")) {
                deletePhone();
            } else if (choice.equals("5")) {
                printPhones();
            } else if (choice.equals("6")) {
                sortPhones();
            } else if (!choice.equals("7")) {
                System.out.println("Error: choose a number from 1 to 7");
            }
        }
        PhoneFileManager.save(store, FILE_NAME);
        System.out.println("Goodbye!");
    }

    /** Prints the program header. */
    private static void printHeader() {
        System.out.println("=================================");
        System.out.println(" Phone Manager");
        System.out.println(" Practical work 17");
        System.out.println(" Author: Illia Hyrenko");
        System.out.println("=================================");
    }

    /** Prints the main menu. */
    private static void printMenu() {
        System.out.println();
        System.out.println("1. Search phone");
        System.out.println("2. Create new phone");
        System.out.println("3. Modify phone");
        System.out.println("4. Delete phone");
        System.out.println("5. Show all phones");
        System.out.println("6. Show sorted phones");
        System.out.println("7. Exit");
    }

    /** Prints the search menu. */
    private static void printSearchMenu() {
        System.out.println();
        System.out.println("1. Search by brand");
        System.out.println("2. Search by price range");
        System.out.println("3. Search by color");
        System.out.println("4. Search by UUID");
        System.out.println("0. Back to main menu");
    }

    /** Asks for the search criterion and shows the result. */
    private static void searchPhones() {
        printSearchMenu();
        String choice = input("Search by: ");
        try {
            if (choice.equals("1")) {
                printResults(store.findByBrand(input("Brand: ")));
            } else if (choice.equals("2")) {
                double min = Double.parseDouble(input("Min price: "));
                double max = Double.parseDouble(input("Max price: "));
                printResults(store.findByPriceRange(min, max));
            } else if (choice.equals("3")) {
                printResults(store.findByColor(inputColor()));
            } else if (choice.equals("4")) {
                printUuidResult(store.findByUuid(input("UUID: ")));
            } else if (!choice.equals("0")) {
                System.out.println("Error: choose a number from 0 to 4");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Prints the menu with phone types. */
    private static void printTypeMenu() {
        System.out.println();
        System.out.println("1. Basic phone");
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
     * Reads data from the keyboard and adds the phone to the store.
     * If the data is wrong, prints an error and returns to the menu.
     *
     * @param type menu item: 1 - basic phone, 2 - smartphone, 3 - keypad phone,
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

            Phone phone;
            if (type.equals("2")) {
                String os = input("Operating system: ");
                phone = new SmartPhone(brand, model, memory, price, color, year, os);
            } else if (type.equals("3")) {
                int buttonCount = Integer.parseInt(input("Number of buttons: "));
                phone = new KeypadPhone(brand, model, memory, price, color, year, buttonCount);
            } else if (type.equals("4")) {
                String os = input("Operating system: ");
                int refreshRate = Integer.parseInt(input("Refresh rate (Hz): "));
                phone = new GamingPhone(brand, model, memory, price, color, year, os, refreshRate);
            } else if (type.equals("5")) {
                int buttonCount = Integer.parseInt(input("Number of buttons: "));
                String ipRating = input("IP rating: ");
                phone = new RuggedPhone(brand, model, memory, price, color, year, buttonCount, ipRating);
            } else {
                phone = new BasicPhone(brand, model, memory, price, color, year);
            }

            int quantity = Integer.parseInt(input("Quantity: "));
            if (store.addNewPhone(phone, quantity)) {
                System.out.println("Phone added");
            } else {
                System.out.println("Phone already exists, quantity updated");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (InvalidFieldValueException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Prints all phones of the store. */
    private static void printPhones() {
        ArrayList<StoreItem> items = store.getItems();
        if (items.isEmpty()) {
            System.out.println("The list is empty");
        } else {
            System.out.println(store.getName() + ":");
            printList(items);
        }
    }

    /** Prints the sorting menu. */
    private static void printSortMenu() {
        System.out.println();
        System.out.println("1. Sort by model");
        System.out.println("2. Sort by price (cheap first)");
        System.out.println("3. Sort by year (new first)");
        System.out.println("0. Back to main menu");
    }

    /** Asks for the sorting criterion and shows the sorted phones. */
    private static void sortPhones() {
        printSortMenu();
        String choice = input("Sort by: ");
        if (choice.equals("1")) {
            printSortedPhones(Store.getModelComparator(), "model");
        } else if (choice.equals("2")) {
            printSortedPhones(Store.getPriceComparator(), "price");
        } else if (choice.equals("3")) {
            printSortedPhones(Store.getYearComparator(), "year");
        } else if (!choice.equals("0")) {
            System.out.println("Error: choose a number from 0 to 3");
        }
    }

    /** Prints all phones sorted by the given comparator. */
    private static void printSortedPhones(Comparator<StoreItem> comparator, String criterion) {
        ArrayList<StoreItem> items = store.getSortedItems(comparator);
        if (items.isEmpty()) {
            System.out.println("The list is empty");
        } else {
            System.out.println("Phones sorted by " + criterion + ":");
            printList(items);
        }
    }

    /** Prints the phone found by UUID. */
    private static void printUuidResult(StoreItem item) {
        if (item == null) {
            System.out.println("No phone found with this UUID");
        } else {
            System.out.println("Phone found:");
            System.out.println(item);
        }
    }

    /**
     * Shows the phones and asks for the number of one of them.
     * Returns null if the store is empty or the user cancels.
     *
     * @return chosen phone or null
     * @throws NumberFormatException    if the number is not a number
     * @throws IllegalArgumentException if the number is out of range
     */
    private static Phone selectPhone() {
        ArrayList<StoreItem> items = store.getItems();
        Phone phone = null;
        if (items.isEmpty()) {
            System.out.println("The list is empty");
        } else {
            printList(items);
            int number = Integer.parseInt(input("Phone number (0 - cancel): "));
            if (number == 0) {
                System.out.println("Cancelled");
            } else if (number < 1 || number > items.size()) {
                throw new IllegalArgumentException("Phone number is out of range");
            } else {
                phone = items.get(number - 1).getPhone();
            }
        }
        return phone;
    }

    /** Prints the attributes that can be changed for this type of phone. */
    private static void printAttributeMenu(Phone phone) {
        System.out.println();
        System.out.println("1. Brand");
        System.out.println("2. Model");
        System.out.println("3. Memory");
        System.out.println("4. Price");
        System.out.println("5. Color");
        System.out.println("6. Year");
        if (phone instanceof SmartPhone) {
            System.out.println("7. Operating system");
        } else if (phone instanceof KeypadPhone) {
            System.out.println("7. Number of buttons");
        }
        if (phone instanceof GamingPhone) {
            System.out.println("8. Refresh rate");
        } else if (phone instanceof RuggedPhone) {
            System.out.println("8. IP rating");
        }
        System.out.println("0. Cancel");
    }

    /**
     * Asks for an attribute and a new value and sets it to the phone.
     *
     * @param phone phone to change, it is a copy of the phone from the store
     * @return true if the attribute was changed, false if the user cancelled or chose a wrong number
     * @throws NumberFormatException    if a number was expected
     * @throws IllegalArgumentException if the new value is wrong
     */
    private static boolean changeAttribute(Phone phone) {
        printAttributeMenu(phone);
        String choice = input("Attribute: ");
        boolean changed = true;
        if (choice.equals("1")) {
            phone.setBrand(input("New brand: "));
        } else if (choice.equals("2")) {
            phone.setModel(input("New model: "));
        } else if (choice.equals("3")) {
            phone.setMemory(Integer.parseInt(input("New memory (GB): ")));
        } else if (choice.equals("4")) {
            phone.setPrice(Double.parseDouble(input("New price: ")));
        } else if (choice.equals("5")) {
            phone.setColor(inputColor());
        } else if (choice.equals("6")) {
            phone.setYear(Integer.parseInt(input("New year: ")));
        } else if (choice.equals("7") && phone instanceof SmartPhone) {
            ((SmartPhone) phone).setOs(input("New operating system: "));
        } else if (choice.equals("7") && phone instanceof KeypadPhone) {
            ((KeypadPhone) phone).setButtonCount(Integer.parseInt(input("New number of buttons: ")));
        } else if (choice.equals("8") && phone instanceof GamingPhone) {
            ((GamingPhone) phone).setRefreshRate(Integer.parseInt(input("New refresh rate (Hz): ")));
        } else if (choice.equals("8") && phone instanceof RuggedPhone) {
            ((RuggedPhone) phone).setIpRating(input("New IP rating: "));
        } else {
            changed = false;
            if (choice.equals("0")) {
                System.out.println("Modification cancelled");
            } else {
                System.out.println("Error: wrong attribute number");
            }
        }
        return changed;
    }

    /**
     * Lets the user choose a phone and an attribute, changes a copy of the phone
     * and gives it to the store. If the data is wrong, prints an error and
     * the phone in the store stays the same.
     */
    private static void modifyPhone() {
        try {
            Phone old = selectPhone();
            if (old != null) {
                Phone changed = old.copy();
                if (changeAttribute(changed)) {
                    store.update(old, changed);
                    System.out.println("Phone updated");
                }
            }
        } catch (ObjectNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (DuplicateObjectException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (InvalidFieldValueException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Lets the user choose a phone, asks for confirmation and removes the phone
     * with all its quantity from the store.
     */
    private static void deletePhone() {
        try {
            Phone phone = selectPhone();
            if (phone != null) {
                String answer = input("Delete " + phone.getBrand() + " " + phone.getModel() + "? (y/n): ");
                if (answer.equalsIgnoreCase("y")) {
                    store.delete(phone);
                    System.out.println("Phone deleted");
                } else {
                    System.out.println("Deletion cancelled");
                }
            }
        } catch (ObjectNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Prints the search result. */
    private static void printResults(ArrayList<StoreItem> found) {
        if (found.isEmpty()) {
            System.out.println("No phones found");
        } else {
            System.out.println("Phones found: " + found.size());
            printList(found);
        }
    }

    /** Prints numbered store items. */
    private static void printList(ArrayList<StoreItem> list) {
        int number = 1;
        for (StoreItem item : list) {
            System.out.println(number + ". " + item);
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