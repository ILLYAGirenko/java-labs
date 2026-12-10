package com.example;

import java.util.ArrayList;

/**
 * Phone store that contains a list of phones.
 */
public class PhoneStore {
    private String name;
    private ArrayList<Phone> phones;

    /**
     * Creates an empty store.
     *
     * @param name store name, must not be empty
     * @throws IllegalArgumentException if name is null or empty
     */
    public PhoneStore(String name) {
        setName(name);
        phones = new ArrayList<>();
    }

    /** Returns the store name. */
    public String getName() {
        return name;
    }

    /** Sets the name, throws IllegalArgumentException if it is empty. */
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Store name must not be empty");
        }
        this.name = name;
    }

    /**
     * Adds a phone to the store.
     *
     * @param phone phone to add, must not be null
     * @throws IllegalArgumentException if phone is null
     */
    public void addPhone(Phone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        phones.add(phone);
    }

    /**
     * Returns the phone by its index.
     *
     * @param index index in the list, from 0
     * @return phone with this index
     * @throws IllegalArgumentException if index is out of range
     */
    public Phone getPhone(int index) {
        if (index < 0 || index >= phones.size()) {
            throw new IllegalArgumentException("Phone number is out of range");
        }
        return phones.get(index);
    }

    /** Returns the number of phones in the store. */
    public int getSize() {
        return phones.size();
    }

    /** Returns the store name and the number of phones. */
    @Override
    public String toString() {
        return "PhoneStore{name='" + name + "', phones=" + phones.size() + "}";
    }
}