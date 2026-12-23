package com.example;

import java.util.Objects;

/**
 * Represents a rugged keypad phone with protection from water and dust.
 */
public class RuggedPhone extends KeypadPhone {
    private String ipRating;

    /**
     * Creates a rugged phone.
     *
     * @param brand       phone brand, must not be empty
     * @param model       phone model, must not be empty
     * @param memory      memory in GB, must be positive
     * @param price       price, must be positive
     * @param color       phone color, must not be null
     * @param year        release year, from 2007 to 2030
     * @param buttonCount number of buttons, must be positive
     * @param ipRating    protection rating, for example IP68, must not be empty
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public RuggedPhone(String brand, String model, int memory, double price, Color color, int year,
                       int buttonCount, String ipRating) {
        super(brand, model, memory, price, color, year, buttonCount);
        setIpRating(ipRating);
    }

    /**
     * Creates a copy of another rugged phone.
     *
     * @param other rugged phone to copy, must not be null
     * @throws IllegalArgumentException if other is null
     */
    public RuggedPhone(RuggedPhone other) {
        super(other);
        setIpRating(other.ipRating);
    }

    /** Returns the protection rating. */
    public String getIpRating() {
        return ipRating;
    }

    /** Sets the protection rating, throws IllegalArgumentException if it is empty. */
    public void setIpRating(String ipRating) {
        if (ipRating == null || ipRating.isEmpty()) {
            throw new InvalidFieldValueException("IP rating must not be empty");
        }
        this.ipRating = ipRating;
    }

    /** Returns a copy of this rugged phone. */
    @Override
    public Phone copy() {
        return new RuggedPhone(this);
    }

    /** Returns a line with the type and all fields for the file. */
    @Override
    public String toFileString() {
        return super.toFileString() + ";" + ipRating;
    }

    /** Returns a string with the type and all fields of the rugged phone. */
    @Override
    public String toString() {
        return "RuggedPhone: " + super.toString() + ", ipRating='" + ipRating + "'";
    }

    /** Compares two rugged phones by all fields. */
    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Objects.equals(ipRating, ((RuggedPhone) o).ipRating);
    }

    /** Returns a hash code based on all fields. */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), ipRating);
    }
}