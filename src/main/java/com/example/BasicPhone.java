package com.example;

/**
 * Represents a simple phone without additional features.
 */
public class BasicPhone extends Phone {

    /**
     * Creates a basic phone.
     *
     * @param brand  phone brand, must not be empty
     * @param model  phone model, must not be empty
     * @param memory memory in GB, must be positive
     * @param price  price, must be positive
     * @param color  phone color, must not be null
     * @param year   release year, from 2007 to 2030
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public BasicPhone(String brand, String model, int memory, double price, Color color, int year) {
        super(brand, model, memory, price, color, year);
    }

    /**
     * Creates a copy of another basic phone.
     *
     * @param other basic phone to copy, must not be null
     * @throws IllegalArgumentException if other is null
     */
    public BasicPhone(BasicPhone other) {
        super(other);
    }

    /** Returns a copy of this basic phone. */
    @Override
    public Phone copy() {
        return new BasicPhone(this);
    }

    /** Returns a string with the type and all fields of the basic phone. */
    @Override
    public String toString() {
        return "BasicPhone: " + super.toString();
    }
}