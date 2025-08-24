package com.smartcart.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest {

    private Cart cart;
    private Item item1;
    private Item item2;

    @BeforeEach
    void setUp() {
        cart = new Cart();
        item1 = new Item("Laptop", 1200.00, 1);
        item2 = new Item("Mouse", 25.00, 2);
    }

    @Test
    void testAddItem() {
        cart.addItem(item1);
        assertEquals(1, cart.getItems().size());
        assertEquals(1, cart.getTotalItems());
        cart.addItem(new Item("Laptop", 1200.00, 1));
        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getTotalItems());
    }

    @Test
    void testRemoveItem() {
        cart.addItem(item1);
        cart.addItem(item2);
        cart.removeItem("Laptop", 1);
        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getTotalItems());

        cart.addItem(new Item("Keyboard", 100.00, 3));
        cart.removeItem("Keyboard", 2);
        assertEquals(1, cart.getItems().stream().filter(i -> i.getName().equals("Keyboard")).findFirst().get().getQuantity());

        cart.removeItem("Mouse", 2);
        cart.removeItem("Keyboard", 1);
        assertTrue(cart.isEmpty());
    }

    @Test
    void testCalculateSubtotal() {
        cart.addItem(item1);
        cart.addItem(item2);
        assertEquals(1200.00 + (25.00 * 2), cart.calculateSubtotal());
    }

    @Test
    void testCalculateTotalWithNoDiscount() {
        cart.addItem(item1);
        cart.addItem(item2);
        assertEquals(1250.00, cart.calculateTotal());
    }

    @Test
    void testCalculateTotalWithPercentageDiscount() {
        cart.addItem(item1);
        cart.addItem(item2);
        cart.setDiscountStrategy(new PercentageDiscount(10));
        assertEquals(1250.00 * 0.9, cart.calculateTotal(), 0.001);
    }

    @Test
    void testCalculateTotalWithFixedAmountDiscount() {
        cart.addItem(item1);
        cart.addItem(item2);
        cart.setDiscountStrategy(new FixedAmountDiscount(50));
        assertEquals(1250.00 - 50, cart.calculateTotal(), 0.001);
    }

    @Test
    void testSetDiscountStrategyNull() {
        assertThrows(IllegalArgumentException.class, () -> cart.setDiscountStrategy(null));
    }

    @Test
    void testRemoveNonExistentItem() {
        cart.addItem(item1);
        cart.removeItem("NonExistentItem", 1);
        assertEquals(1, cart.getItems().size());
    }

    @Test
    void testAddItemNull() {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null));
    }

    @Test
    void testRemoveItemNegativeQuantity() {
        cart.addItem(item1);
        assertThrows(IllegalArgumentException.class, () -> cart.removeItem("Laptop", -1));
    }

    @Test
    void testRemoveItemEmptyName() {
        cart.addItem(item1);
        assertThrows(IllegalArgumentException.class, () -> cart.removeItem("", 1));
    }
}

