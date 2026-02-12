package org.Task1.Quetion7;

public class Item {

    // Attributes of the item
    private String name;
    private double price;
    private int quantity;

    // Constructor to initialize item details
    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate subtotal for this specific item
    public double getItemTotal() {
        return price * quantity;
    }

    // Getter methods (Encapsulation)
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}