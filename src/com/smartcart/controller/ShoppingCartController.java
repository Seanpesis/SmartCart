package com.smartcart.controller;

import com.smartcart.model.*;
import com.smartcart.view.ShoppingCartView;

public class ShoppingCartController {
    private Cart model;
    private ShoppingCartView view;
    private final String persistenceFilePath = "cart.ser";

    public ShoppingCartController(Cart model, ShoppingCartView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        this.model = CartPersistenceManager.loadCart(persistenceFilePath);

        boolean running = true;
        while (running) {
            view.displayMenu();
            String choice = view.getUserInput("Enter your choice:");
            switch (choice) {
                case "1":
                    processAddItem();
                    break;
                case "2":
                    processRemoveItem();
                    break;
                case "3":
                    displayCartDetails();
                    break;
                case "4":
                    processApplyDiscount();
                    break;
                case "5":
                    saveCartState();
                    running = false;
                    view.displayMessage("Exiting SmartCart. Goodbye!");
                    break;
                default:
                    view.displayMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void processAddItem() {
        String name = view.getUserInput("Enter item name:");
        double price = 0;
        int quantity = 0;
        try {
            price = Double.parseDouble(view.getUserInput("Enter item price:"));
            quantity = Integer.parseInt(view.getUserInput("Enter item quantity:"));
            if (price < 0 || quantity < 0) {
                view.displayMessage("Price and quantity cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            view.displayMessage("Invalid input for price or quantity. Please enter a number.");
            return;
        }

        Item item = new Item(name, price, quantity);
        model.addItem(item);
        view.displayMessage(name + " added to cart.");
        view.displayCart(model);
    }

    private void processRemoveItem() {
        String name = view.getUserInput("Enter name of item to remove:");
        int quantity = 0;
        try {
            quantity = Integer.parseInt(view.getUserInput("Enter quantity to remove:"));
            if (quantity < 0) {
                view.displayMessage("Quantity to remove cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            view.displayMessage("Invalid input for quantity. Please enter a number.");
            return;
        }
        if (model.removeItem(name, quantity)) {
            view.displayMessage(name + " removed from cart.");
        } else {
            view.displayMessage("Item '" + name + "' not found in cart or quantity to remove is invalid.");
        }
        view.displayCart(model);
    }

    private void displayCartDetails() {
        view.displayCart(model);
    }

    private void processApplyDiscount() {
        view.displayDiscountOptions();
        String discountChoice = view.getUserInput("Enter discount choice:");
        DiscountStrategy strategy = new NoDiscount();

        try {
            switch (discountChoice) {
                case "1":
                    double percentage = Double.parseDouble(view.getUserInput("Enter percentage (e.g., 10 for 10%):"));
                    strategy = new PercentageDiscount(percentage);
                    break;
                case "2":
                    double amount = Double.parseDouble(view.getUserInput("Enter fixed amount (e.g., 5.00):"));
                    strategy = new FixedAmountDiscount(amount);
                    break;
                case "3":
                    strategy = new NoDiscount();
                    break;
                default:
                    view.displayMessage("Invalid discount choice. No discount applied.");
                    return;
            }
            model.setDiscountStrategy(strategy);
            view.displayMessage("Discount applied successfully.");
            view.displayCart(model);
        } catch (NumberFormatException e) {
            view.displayMessage("Invalid input for discount value. Please enter a number.");
        } catch (IllegalArgumentException e) {
            view.displayMessage("Error applying discount: " + e.getMessage());
        }
    }

    private void saveCartState() {
        CartPersistenceManager.saveCart(model, persistenceFilePath);
    }

    public static void main(String[] args) {
        ShoppingCartView view = new ShoppingCartView();
        Cart cart = new Cart();
        ShoppingCartController controller = new ShoppingCartController(cart, view);
        try {
            controller.start();
        } finally {
            view.closeScanner();
        }
    }
}

