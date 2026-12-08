package com.example;

import java.util.Objects;

public class Phone {
    private String brand;
    private String model;
    private int memory;
    private double price;
    private String color;
    private int year;

    public Phone(String brand, String model, int memory, double price, String color, int year) {
        this.brand = brand;
        this.model = model;
        this.memory = memory;
        this.price = price;
        this.color = color;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMemory() {
        return memory;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {return color; }

    public void setColor(String color) {this.color = color; }

    public int getYear() { return year;}

    public void setYear(int year) {this.year = year; }

    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model + "', memory=" + memory + "GB, price=" + price
                + ", color='" + color + "', year=" + year + "}";
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, memory, price, color, year);
    }
}