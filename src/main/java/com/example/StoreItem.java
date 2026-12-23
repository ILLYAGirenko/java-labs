package com.example;

/**
 * A phone in the store together with its quantity.
 */
public class StoreItem implements Comparable<StoreItem> {
    private Phone phone;
    private Integer quantity;

    /**
     * Creates a store item.
     *
     * @param phone    phone, must not be null
     * @param quantity number of phones, must be positive
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public StoreItem(Phone phone, int quantity) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        this.phone = phone;
        setQuantity(quantity);
    }

    /** Returns the phone. */
    public Phone getPhone() {
        return phone;
    }

    /** Sets the phone, throws IllegalArgumentException if it is null. */
    public void setPhone(Phone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        this.phone = phone;
    }

    /** Returns the quantity. */
    public int getQuantity() {
        return quantity;
    }

    /** Sets the quantity, throws IllegalArgumentException if it is not positive. */
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new InvalidFieldValueException("Quantity must be positive");
        }
        this.quantity = quantity;
    }

    /** Compares store items by their phones. */
    @Override
    public int compareTo(StoreItem other) {
        return phone.compareTo(other.phone);
    }

    /** Returns the phone and its quantity as a string. */
    @Override
    public String toString() {
        return phone + ", quantity=" + quantity;
    }
}