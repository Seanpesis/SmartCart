package com.smartcart.model;

public class PercentageDiscount implements DiscountStrategy, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private double percentage;

    public PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100.");
        }
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double total) {
        return total * (1 - percentage / 100);
    }
}

