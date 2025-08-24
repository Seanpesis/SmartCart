package com.smartcart.model;

public interface DiscountStrategy extends java.io.Serializable {
    double applyDiscount(double total);
}

