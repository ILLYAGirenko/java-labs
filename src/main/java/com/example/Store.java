package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.UUID;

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
            throw new InvalidFieldValueException("Quantity must be positive");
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

    /** Returns a sorted copy of the items, the store itself is not changed. */
    public ArrayList<StoreItem> getSortedItems() {
        ArrayList<StoreItem> sorted = getItems();
        Collections.sort(sorted);
        return sorted;
    }

    /**
     * Returns a copy of the items sorted by the given comparator,
     * the store itself is not changed.
     *
     * @param comparator sorting rule, must not be null
     * @return new sorted list
     * @throws IllegalArgumentException if the comparator is null
     */
    public ArrayList<StoreItem> getSortedItems(Comparator<StoreItem> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator must not be null");
        }
        ArrayList<StoreItem> sorted = getItems();
        Collections.sort(sorted, comparator);
        return sorted;
    }

    /** Returns a comparator that sorts by model, then by brand. */
    public static Comparator<StoreItem> getModelComparator() {
        return (o1, o2) -> o1.compareTo(o2);
    }

    /** Returns a comparator that sorts by price, cheap phones first. */
    public static Comparator<StoreItem> getPriceComparator() {
        return (o1, o2) -> Double.compare(o1.getPhone().getPrice(), o2.getPhone().getPrice());
    }

    /** Returns a comparator that sorts by release year, new phones first. */
    public static Comparator<StoreItem> getYearComparator() {
        return (o1, o2) -> Integer.compare(o2.getPhone().getYear(), o1.getPhone().getYear());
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

    /**
     * Finds phones with the given brand, letter case is ignored.
     *
     * @param brand brand to find
     * @return new list with found items, empty if there are none
     */
    public ArrayList<StoreItem> findByBrand(String brand) {
        ArrayList<StoreItem> found = new ArrayList<>();
        for (StoreItem item : items) {
            if (item.getPhone().getBrand().equalsIgnoreCase(brand)) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Finds phones with a price from min to max inclusive.
     *
     * @param min minimum price
     * @param max maximum price
     * @return new list with found items, empty if there are none
     * @throws IllegalArgumentException if min is negative or greater than max
     */
    public ArrayList<StoreItem> findByPriceRange(double min, double max) {
        if (min < 0 || min > max) {
            throw new IllegalArgumentException("Wrong price range");
        }
        ArrayList<StoreItem> found = new ArrayList<>();
        for (StoreItem item : items) {
            double price = item.getPhone().getPrice();
            if (price >= min && price <= max) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Finds phones with the given color.
     *
     * @param color color to find
     * @return new list with found items, empty if there are none
     */
    public ArrayList<StoreItem> findByColor(Color color) {
        ArrayList<StoreItem> found = new ArrayList<>();
        for (StoreItem item : items) {
            if (item.getPhone().getColor() == color) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Finds the item whose phone has the given UUID.
     *
     * @param text UUID as a string
     * @return found item or null if there is none
     * @throws IllegalArgumentException if the string is not a correct UUID
     */
    public StoreItem findByUuid(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Wrong UUID format");
        }
        UUID uuid;
        try {
            uuid = UUID.fromString(text);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Wrong UUID format");
        }
        StoreItem result = null;
        for (StoreItem item : items) {
            if (item.getPhone().getUuid().equals(uuid)) {
                result = item;
            }
        }
        return result;
    }

    /**
     * Replaces the data of an existing phone with the data of a new phone.
     * The quantity and the UUID of the existing phone are kept.
     *
     * @param existing phone that is in the store, must not be null
     * @param newPhone phone with the new data, must not be null
     * @return true if the phone was updated
     * @throws IllegalArgumentException   if a parameter is null
     * @throws ObjectNotFoundException    if the existing phone is not in the store
     * @throws DuplicateObjectException   if the store already has another phone with the new data
     */
    public boolean update(Phone existing, Phone newPhone) {
        if (existing == null || newPhone == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        StoreItem item = findItem(existing);
        if (item == null) {
            throw new ObjectNotFoundException("Phone not found");
        }
        StoreItem other = findItem(newPhone);
        if (other != null && other != item) {
            throw new DuplicateObjectException("Phone with such data already exists");
        }
        newPhone.setUuid(item.getPhone().getUuid());
        item.setPhone(newPhone);
        return true;
    }

    /**
     * Removes the item with the given phone from the store.
     *
     * @param existing phone to remove, must not be null
     * @return true if the phone was removed
     * @throws IllegalArgumentException if the phone is null
     * @throws ObjectNotFoundException  if the phone is not in the store
     */
    public boolean delete(Phone existing) {
        if (existing == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        StoreItem item = findItem(existing);
        if (item == null) {
            throw new ObjectNotFoundException("Phone not found");
        }
        items.remove(item);
        return true;
    }
}