package com.example;

import java.util.ArrayList;

/**
 * A phone store that keeps phones and their quantity.
 */
public class Store {
    private String name;
    private ArrayList<StoreItem> items = new ArrayList<>();

    /**
     * Creates an empty store.
     *
     * @param name store name, must not be empty
     * @throws IllegalArgumentException if the name is empty
     */
    public Store(String name) {
        setName(name);
    }

    /** Returns the store name. */
    public String getName() {
        return name;
    }

    /** Sets the store name, throws IllegalArgumentException if it is empty. */
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Store name must not be empty");
        }
        this.name = name;
    }

    /**
     * Adds a phone to the store. If the same phone is already there,
     * only its quantity is increased.
     *
     * @param ph       phone to add, must not be null
     * @param quantity number of phones, must be positive
     * @return true if a new item was added, false if the quantity was changed
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public boolean addNewPhone(Phone ph, int quantity) {
        if (ph == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        StoreItem item = findItem(ph);
        boolean isNew = item == null;
        if (isNew) {
            items.add(new StoreItem(ph, quantity));
        } else {
            item.setQuantity(item.getQuantity() + quantity);
        }
        return isNew;
    }

    /** Returns a new list with all items of the store. */
    public ArrayList<StoreItem> getItems() {
        return new ArrayList<>(items);
    }

    /** Returns the item with an equal phone or null if there is none. */
    private StoreItem findItem(Phone ph) {
        StoreItem result = null;
        for (StoreItem item : items) {
            if (item.getPhone().equals(ph)) {
                result = item;
            }
        }
        return result;
    }
}