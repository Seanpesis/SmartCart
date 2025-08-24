package com.smartcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PercentageDiscountTest {

    @Test
    void testApplyDiscount() {
        PercentageDiscount discount = new PercentageDiscount(10);
        assertEquals(90.0, discount.applyDiscount(100.0), 0.001);
        assertEquals(0.0, discount.applyDiscount(0.0), 0.001);
        assertEquals(45.0, discount.applyDiscount(50.0), 0.001);
    }

    @Test
    void testApplyDiscountWithZeroPercentage() {
        PercentageDiscount discount = new PercentageDiscount(0);
        assertEquals(100.0, discount.applyDiscount(100.0), 0.001);
    }

    @Test
    void testApplyDiscountWithHundredPercentage() {
        PercentageDiscount discount = new PercentageDiscount(100);
        assertEquals(0.0, discount.applyDiscount(100.0), 0.001);
    }

    @Test
    void testPercentageDiscountNegativePercentage() {
        assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(-5));
    }

    @Test
    void testPercentageDiscountOverHundredPercentage() {
        assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(101));
    }
}

