package com.smartcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FixedAmountDiscountTest {

    @Test
    void testApplyDiscount() {
        FixedAmountDiscount discount = new FixedAmountDiscount(10.0);
        assertEquals(90.0, discount.applyDiscount(100.0), 0.001);
        assertEquals(0.0, discount.applyDiscount(5.0), 0.001);
        assertEquals(40.0, discount.applyDiscount(50.0), 0.001);
    }

    @Test
    void testApplyDiscountWithZeroAmount() {
        FixedAmountDiscount discount = new FixedAmountDiscount(0.0);
        assertEquals(100.0, discount.applyDiscount(100.0), 0.001);
    }

    @Test
    void testFixedAmountDiscountNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> new FixedAmountDiscount(-5.0));
    }
}

