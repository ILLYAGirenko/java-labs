package com.example;

import java.util.Objects;

/**
 * Represents a phone with a keypad.
 */
public class KeypadPhone extends Phone {
    private int buttonCount;

    /**
     * Creates a keypad phone.
     *
     * @param brand       phone brand, must not be empty
     * @param model       phone model, must not be empty
     * @param memory      memory in GB, must be positive
     * @param price       price, must be positive
     * @param color       phone color, must not be null
     * @param year        release year, from 2007 to 2030
     * @param buttonCount number of buttons, must be positive
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public KeypadPhone(String brand, String model, int memory, double price, Color color, int year,
                       int buttonCount) {
        super(brand, model, memory, price, color, year);
        setButtonCount(buttonCount);
    }

    /**
     * Creates a copy of another keypad phone.
     *
     * @param other keypad phone to copy, must not be null
     * @throws IllegalArgumentException if other is null
     */
    public KeypadPhone(KeypadPhone other) {
        super(other);
        setButtonCount(other.buttonCount);
    }

    /** Returns the number of buttons. */
    public int getButtonCount() {
        return buttonCount;
    }

    /** Sets the number of buttons, throws IllegalArgumentException if it is not positive. */
    public void setButtonCount(int buttonCount) {
        if (buttonCount <= 0) {
            throw new InvalidFieldValueException("Button count must be positive");
        }
        this.buttonCount = buttonCount;
    }

    /** Returns a copy of this keypad phone. */
    @Override
    public Phone copy() {
        return new KeypadPhone(this);
    }

    /** Returns a line with the type and all fields for the file. */
    @Override
    public String toFileString() {
        return super.toFileString() + ";" + buttonCount;
    }

    /** Returns a string with the type and all fields of the keypad phone. */
    @Override
    public String toString() {
        return "KeypadPhone: " + super.toString() + ", buttons=" + buttonCount;
    }

    /** Compares two keypad phones by all fields. */
    @Override
    public boolean equals(Object o) {
        return super.equals(o) && buttonCount == ((KeypadPhone) o).buttonCount;
    }

    /** Returns a hash code based on all fields. */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), buttonCount);
    }
}