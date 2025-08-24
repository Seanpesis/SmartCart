package com.smartcart.model;

public class FixedAmountDiscount implements DiscountStrategy, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private double amount;

    public FixedAmountDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Discount amount cannot be negative.");
        }
        this.amount = amount;
    }

    @Override
    public double applyDiscount(double total) {
        return Math.max(0, total - amount);
    }
}

