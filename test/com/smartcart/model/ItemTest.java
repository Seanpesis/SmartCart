package com.smartcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {

    @Test
    void testItemCreationAndGetters() {
        Item item = new Item("Laptop", 1200.00, 1);
        assertEquals("Laptop", item.getName());
        assertEquals(1200.00, item.getPrice());
        assertEquals(1, item.getQuantity());
    }

    @Test
    void testSetQuantity() {
        Item item = new Item("Mouse", 25.00, 2);
        item.setQuantity(5);
        assertEquals(5, item.getQuantity());
    }

    @Test
    void testSetQuantityNegative() {
        Item item = new Item("Keyboard", 75.00, 1);
        assertThrows(IllegalArgumentException.class, () -> item.setQuantity(-1));
    }

    @Test
    void testGetTotalPrice() {
        Item item = new Item("Monitor", 300.00, 2);
        assertEquals(600.00, item.getTotalPrice());
    }

    @Test
    void testItemCreationNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Item("Book", -10.00, 1));
    }

    @Test
    void testItemCreationNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new Item("Pen", 1.00, -5));
    }
}

