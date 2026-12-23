package com.example;

import java.util.Objects;

/**
 * Represents a smartphone with an operating system.
 */
public class SmartPhone extends Phone {
    private String os;

    /**
     * Creates a smartphone.
     *
     * @param brand  phone brand, must not be empty
     * @param model  phone model, must not be empty
     * @param memory memory in GB, must be positive
     * @param price  price, must be positive
     * @param color  phone color, must not be null
     * @param year   release year, from 2007 to 2030
     * @param os     operating system, must not be empty
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public SmartPhone(String brand, String model, int memory, double price, Color color, int year, String os) {
        super(brand, model, memory, price, color, year);
        setOs(os);
    }

    /**
     * Creates a copy of another smartphone.
     *
     * @param other smartphone to copy, must not be null
     * @throws IllegalArgumentException if other is null
     */
    public SmartPhone(SmartPhone other) {
        super(other);
        setOs(other.os);
    }

    /** Returns the operating system. */
    public String getOs() {
        return os;
    }

    /** Sets the operating system, throws IllegalArgumentException if it is empty. */
    public void setOs(String os) {
        if (os == null || os.isEmpty()) {
            throw new InvalidFieldValueException("OS must not be empty");
        }
        this.os = os;
    }

    /** Returns a copy of this smartphone. */
    @Override
    public Phone copy() {
        return new SmartPhone(this);
    }

    /** Returns a line with the type and all fields for the file. */
    @Override
    public String toFileString() {
        return super.toFileString() + ";" + os;
    }

    /** Returns a string with the type and all fields of the smartphone. */
    @Override
    public String toString() {
        return "SmartPhone: " + super.toString() + ", os='" + os + "'";
    }

    /** Compares two smartphones by all fields. */
    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Objects.equals(os, ((SmartPhone) o).os);
    }

    /** Returns a hash code based on all fields. */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), os);
    }
}