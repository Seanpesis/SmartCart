package com.smartcart.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.*;

public class CartPersistenceManagerTest {

    private static final String TEST_FILE = "test_cart.ser";
    private Cart testCart;

    @BeforeEach
    void setUp() {
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
        testCart = new Cart();
    }

    @AfterEach
    void tearDown() {
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testSaveAndLoadEmptyCart() {
        CartPersistenceManager.saveCart(testCart, TEST_FILE);
        Cart loadedCart = CartPersistenceManager.loadCart(TEST_FILE);
        assertNotNull(loadedCart);
        assertTrue(loadedCart.isEmpty());
    }

    @Test
    void testSaveAndLoadCartWithItems() {
        testCart.addItem(new Item("Laptop", 1200.0, 1));
        testCart.addItem(new Item("Mouse", 25.0, 2));

        CartPersistenceManager.saveCart(testCart, TEST_FILE);
        Cart loadedCart = CartPersistenceManager.loadCart(TEST_FILE);

        assertNotNull(loadedCart);
        assertFalse(loadedCart.isEmpty());
        assertEquals(testCart.getTotalItems(), loadedCart.getTotalItems());
        assertEquals(testCart.calculateTotal(), loadedCart.calculateTotal(), 0.001);

        // Verify items are the same
        assertEquals(testCart.getItems().size(), loadedCart.getItems().size());
        for (Item originalItem : testCart.getItems()) {
            boolean found = false;
            for (Item loadedItem : loadedCart.getItems()) {
                if (originalItem.getName().equals(loadedItem.getName()) &&
                    originalItem.getPrice() == loadedItem.getPrice() &&
                    originalItem.getQuantity() == loadedItem.getQuantity()) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "Item " + originalItem.getName() + " not found in loaded cart.");
        }
    }

    @Test
    void testSaveAndLoadCartWithDiscount() {
        testCart.addItem(new Item("Book", 20.0, 5));
        testCart.setDiscountStrategy(new PercentageDiscount(10)); // 10% off

        CartPersistenceManager.saveCart(testCart, TEST_FILE);
        Cart loadedCart = CartPersistenceManager.loadCart(TEST_FILE);

        assertNotNull(loadedCart);
        assertEquals(testCart.calculateTotal(), loadedCart.calculateTotal(), 0.001);
    }

    @Test
    void testLoadNonExistentFile() {
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete(); // Ensure it doesn't exist
        }
        Cart loadedCart = CartPersistenceManager.loadCart(TEST_FILE);
        assertNotNull(loadedCart);
        assertTrue(loadedCart.isEmpty());
    }
}

