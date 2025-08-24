package com.smartcart.model;

public class NoDiscount implements DiscountStrategy, java.io.Serializable {
    private static final long serialVersionUID = 1L;

    @Override
    public double applyDiscount(double total) {
        return total;
    }
}

