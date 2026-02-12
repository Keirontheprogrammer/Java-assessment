package org.Task1.Quetion7;

import java.util.ArrayList;
import java.util.Scanner;

public class SuperMarket {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        ArrayList<item.Item> items = new ArrayList<>();

        System.out.print("Enter number of items purchased: ");
        int numberOfItems = scanner.nextInt();
        scanner.nextLine(); // Clear buffer


        for (int i = 0; i < numberOfItems; i++) {

            System.out.println("\nEnter details for Item " + (i + 1));

            System.out.print("Item Name: ");
            String name = scanner.nextLine();

            System.out.print("Price: ");
            double price = scanner.nextDouble();

            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            // Create new Item object
            Item item = new Item(name, price, quantity);

            // Add item to the list
            items.add(item);
        }

        // Calculate subtotal
        double subtotal = 0;
        for (Item item : items) {
            subtotal += item.getItemTotal();
        }

        // VAT calculation (8%)
        double vat = subtotal * 0.08;

        // Final total
        double total = subtotal + vat;

        // Display Receipt
        System.out.println("\n========= RECEIPT =========");
        for (Item item : items) {
            System.out.println(item.getName() +
                    " | Price: " + item.getPrice() +
                    " | Qty: " + item.getQuantity() +
                    " | Total: " + item.getItemTotal());
        }

        System.out.println("---------------------------");
        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("VAT (8%%): %.2f\n", vat);
        System.out.printf("Total to Pay: %.2f\n", total);
        System.out.println("---------------------------");

        scanner.close();
    }
}
