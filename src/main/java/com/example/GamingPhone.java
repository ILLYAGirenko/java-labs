package com.example;

import java.util.Objects;

/**
 * Represents a gaming smartphone with a high refresh rate screen.
 */
public class GamingPhone extends SmartPhone {
    private int refreshRate;

    /**
     * Creates a gaming phone.
     *
     * @param brand       phone brand, must not be empty
     * @param model       phone model, must not be empty
     * @param memory      memory in GB, must be positive
     * @param price       price, must be positive
     * @param color       phone color, must not be null
     * @param year        release year, from 2007 to 2030
     * @param os          operating system, must not be empty
     * @param refreshRate screen refresh rate in Hz, must be positive
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public GamingPhone(String brand, String model, int memory, double price, Color color, int year,
                       String os, int refreshRate) {
        super(brand, model, memory, price, color, year, os);
        setRefreshRate(refreshRate);
    }

    /**
     * Creates a copy of another gaming phone.
     *
     * @param other gaming phone to copy, must not be null
     * @throws IllegalArgumentException if other is null
     */
    public GamingPhone(GamingPhone other) {
        super(other);
        setRefreshRate(other.refreshRate);
    }

    /** Returns the refresh rate in Hz. */
    public int getRefreshRate() {
        return refreshRate;
    }

    /** Sets the refresh rate, throws IllegalArgumentException if it is not positive. */
    public void setRefreshRate(int refreshRate) {
        if (refreshRate <= 0) {
            throw new InvalidFieldValueException("Refresh rate must be positive");
        }
        this.refreshRate = refreshRate;
    }

    /** Returns a copy of this gaming phone. */
    @Override
    public Phone copy() {
        return new GamingPhone(this);
    }

    /** Returns a line with the type and all fields for the file. */
    @Override
    public String toFileString() {
        return super.toFileString() + ";" + refreshRate;
    }

    /** Returns a string with the type and all fields of the gaming phone. */
    @Override
    public String toString() {
        return "GamingPhone: " + super.toString() + ", refreshRate=" + refreshRate + "Hz";
    }

    /** Compares two gaming phones by all fields. */
    @Override
    public boolean equals(Object o) {
        return super.equals(o) && refreshRate == ((GamingPhone) o).refreshRate;
    }

    /** Returns a hash code based on all fields. */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), refreshRate);
    }
}