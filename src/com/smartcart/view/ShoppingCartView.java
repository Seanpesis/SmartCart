package com.smartcart.view;

import com.smartcart.model.Cart;
import com.smartcart.model.Item;

import java.util.Scanner;

public class ShoppingCartView {
    private Scanner scanner;

    public ShoppingCartView() {
        this.scanner = new Scanner(System.in);
    }

    public void displayCart(Cart cart) {
        displayMessage("\n--- Current Shopping Cart ---");
        if (cart.isEmpty()) {
            displayMessage("Cart is empty.");
        } else {
            for (Item item : cart.getItems()) {
                displayMessage("- " + item.toString());
            }
            displayMessage(String.format("Subtotal: $%.2f", cart.calculateSubtotal()));
            displayMessage(String.format("Total (with discount): $%.2f", cart.calculateTotal()));
        }
        displayMessage("-----------------------------");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public String getUserInput(String prompt) {
        displayMessage(prompt);
        return scanner.nextLine();
    }

    public void displayMenu() {
        displayMessage("\n--- SmartCart Menu ---");
        displayMessage("1. Add Item");
        displayMessage("2. Remove Item");
        displayMessage("3. View Cart");
        displayMessage("4. Apply Discount");
        displayMessage("5. Exit");
        displayMessage("----------------------");
    }

    public void displayDiscountOptions() {
        displayMessage("\n--- Discount Options ---");
        displayMessage("1. Percentage Discount");
        displayMessage("2. Fixed Amount Discount");
        displayMessage("3. No Discount");
        displayMessage("------------------------");
    }

    public void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}