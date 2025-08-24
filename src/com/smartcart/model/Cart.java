package com.smartcart.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Cart implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<String, Item> items;
    private DiscountStrategy discountStrategy;

    public Cart() {
        this.items = new HashMap<>();
        this.discountStrategy = new NoDiscount();
    }

    public void addItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        if (items.containsKey(item.getName())) {
            Item existingItem = items.get(item.getName());
            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
        } else {
            items.put(item.getName(), item);
        }
    }

    public boolean removeItem(String itemName, int quantity) {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be null or empty.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity to remove cannot be negative.");
        }

        if (items.containsKey(itemName)) {
            Item existingItem = items.get(itemName);
            if (existingItem.getQuantity() <= quantity) {
                items.remove(itemName);
                return true;
            } else {
                existingItem.setQuantity(existingItem.getQuantity() - quantity);
                return true;
            }
        } else {
            return false;
        }
    }

    public int getTotalItems() {
        return items.values().stream().mapToInt(Item::getQuantity).sum();
    }

    public double calculateSubtotal() {
        return items.values().stream().mapToDouble(Item::getTotalPrice).sum();
    }

    public double calculateTotal() {
        double subtotal = calculateSubtotal();
        return discountStrategy.applyDiscount(subtotal);
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Discount strategy cannot be null.");
        }
        this.discountStrategy = strategy;
    }

    public Collection<Item> getItems() {
        return items.values();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

