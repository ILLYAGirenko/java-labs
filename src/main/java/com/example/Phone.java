package com.example;

import java.util.Objects;
import java.util.UUID;

/**
 * Represents a mobile phone.
 */
public abstract class Phone implements Comparable<Phone>, Identifiable {
    private UUID uuid;
    private String brand;
    private String model;
    private int memory;
    private double price;
    private Color color;
    private int year;

    /**
     * Creates a phone and checks all parameters with the setters.
     *
     * @param brand  phone brand, must not be empty
     * @param model  phone model, must not be empty
     * @param memory memory in GB, must be positive
     * @param price  price, must be positive
     * @param color  phone color, must not be null
     * @param year   release year, from 2007 to 2030
     * @throws IllegalArgumentException if any parameter is invalid
     */
    protected Phone(String brand, String model, int memory, double price, Color color, int year) {
        uuid = UUID.randomUUID();
        setBrand(brand);
        setModel(model);
        setMemory(memory);
        setPrice(price);
        setColor(color);
        setYear(year);
    }

    /**
     * Creates a copy of another phone.
     *
     * @param other phone to copy, must not be null
     * @throws IllegalArgumentException if other is null
     */
    protected Phone(Phone other) {
        uuid = UUID.randomUUID();
        if (other == null) {
            throw new IllegalArgumentException("Phone to copy must not be null");
        }
        setBrand(other.brand);
        setModel(other.model);
        setMemory(other.memory);
        setPrice(other.price);
        setColor(other.color);
        setYear(other.year);
    }

    /** Returns the UUID of the phone. */
    @Override
    public UUID getUuid() {
        return uuid;
    }

    /** Sets the UUID, used by Store to keep the UUID when a phone is updated. */
    void setUuid(UUID uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("UUID must not be null");
        }
        this.uuid = uuid;
    }

    /** Returns the brand. */
    public String getBrand() {
        return brand;
    }

    /** Sets the brand, throws IllegalArgumentException if it is empty. */
    public void setBrand(String brand) {
        if (brand == null || brand.isEmpty()) {
            throw new InvalidFieldValueException("Brand must not be empty");
        }
        this.brand = brand;
    }

    /** Returns the model. */
    public String getModel() {
        return model;
    }

    /** Sets the model, throws IllegalArgumentException if it is empty. */
    public void setModel(String model) {
        if (model == null || model.isEmpty()) {
            throw new InvalidFieldValueException("Model must not be empty");
        }
        this.model = model;
    }

    /** Returns the memory in GB. */
    public int getMemory() {
        return memory;
    }

    /** Sets the memory, throws IllegalArgumentException if it is not positive. */
    public void setMemory(int memory) {
        if (memory <= 0) {
            throw new InvalidFieldValueException("Memory must be positive");
        }
        this.memory = memory;
    }

    /** Returns the price. */
    public double getPrice() {
        return price;
    }

    /** Sets the price, throws IllegalArgumentException if it is not positive. */
    public void setPrice(double price) {
        if (price <= 0) {
            throw new InvalidFieldValueException("Price must be positive");
        }
        this.price = price;
    }

    /** Returns the color. */
    public Color getColor() {
        return color;
    }

    /** Sets the color, throws IllegalArgumentException if it is null. */
    public void setColor(Color color) {
        if (color == null) {
            throw new InvalidFieldValueException("Color must not be null");
        }
        this.color = color;
    }

    /** Returns the release year. */
    public int getYear() {
        return year;
    }

    /** Sets the year, throws IllegalArgumentException if it is not between 2007 and 2030. */
    public void setYear(int year) {
        if (year < 2007 || year > 2030) {
            throw new InvalidFieldValueException("Year must be between 2007 and 2030");
        }
        this.year = year;
    }

    /** Returns a line with the type and all fields for the file. */
    public String toFileString() {
        return getClass().getSimpleName() + ";" + brand + ";" + model + ";" + memory + ";" + price
                + ";" + color + ";" + year;
    }

    /** Returns a copy of this phone, every subclass creates its own type. */
    public abstract Phone copy();

    /**
     * Compares phones by model, phones with the same model are compared by brand.
     * Letter case is ignored.
     *
     * @param other phone to compare with
     * @return negative number, zero or positive number
     */
    @Override
    public int compareTo(Phone other) {
        int result = model.compareToIgnoreCase(other.model);
        if (result == 0) {
            result = brand.compareToIgnoreCase(other.brand);
        }
        return result;
    }

    /** Returns a string with all fields of the phone and its UUID. */
    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model + "', memory=" + memory + "GB, price=" + price
                + ", color='" + color + "', year=" + year + ", uuid=" + uuid + "}";
    }

    /** Compares two phones by all fields. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return memory == phone.memory
                && year == phone.year
                && Double.compare(phone.price, price) == 0
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model)
                && Objects.equals(color, phone.color);
    }

    /** Returns a hash code based on all fields. */
    @Override
    public int hashCode() {
        return Objects.hash(brand, model, memory, price, color, year);
    }
}