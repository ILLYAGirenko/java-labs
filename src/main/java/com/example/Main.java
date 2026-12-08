package com.example;

import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(new Phone("Apple", "iPhone 14", 128, 799.99, "Black", 2022));
        phones.add(new Phone("Samsung", "Galaxy S23", 256, 849.50, "Green", 2023));
        phones.add(new Phone("Xiaomi", "Redmi Note 12", 128, 249.00, "Blue", 2023));
        phones.add(new Phone("Google", "Pixel 7", 128, 599.00, "White", 2022));
        phones.add(new Phone("OnePlus", "11", 256, 699.99, "Silver", 2023));

        System.out.println("List of phones:");
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i));
        }

        System.out.println();
        Phone copy = new Phone("Apple", "iPhone 14", 128, 799.99, "Black", 2022);
        System.out.println("First phone equals copy: " + phones.get(0).equals(copy));
        System.out.println("First phone equals second phone: " + phones.get(0).equals(phones.get(1)));
    }
}