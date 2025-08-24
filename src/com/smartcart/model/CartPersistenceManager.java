package com.smartcart.model;

import java.io.*;

public class CartPersistenceManager {

    public static void saveCart(Cart cart, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(cart);
            System.out.println("Cart saved successfully to " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving cart: " + e.getMessage());
        }
    }

    public static Cart loadCart(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Cart cart = (Cart) ois.readObject();
            System.out.println("Cart loaded successfully from " + filePath);
            return cart;
        } catch (FileNotFoundException e) {
            System.out.println("No saved cart found at " + filePath + ". Creating a new cart.");
            return new Cart();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading cart: " + e.getMessage() + ". Creating a new cart.");
            return new Cart();
        }
    }
}

