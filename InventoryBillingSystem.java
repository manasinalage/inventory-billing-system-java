package SyntecxhubInventoryManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class InventoryBillingSystem {

    static class Item {
        int id;
        String name;
        double price;
        int quantity;

        Item(int id, String name, double price, int quantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }

    static ArrayList<Item> inventory = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Inventory Billing System =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Inventory");
            System.out.println("3. Generate Bill");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addItem(sc);
                    break;

                case 2:
                    viewInventory();
                    break;

                case 3:
                    generateBill(sc);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addItem(Scanner sc) {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Item Name: ");
        String name = sc.next();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        inventory.add(new Item(id, name, price, quantity));
        System.out.println("Item added successfully!");
    }

    // View inventory
    static void viewInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        System.out.println("\nID   Name   Price   Quantity");
        for (Item item : inventory) {
            System.out.println(item.id + "   " + item.name + "   " +
                               item.price + "   " + item.quantity);
        }
    }

    static void generateBill(Scanner sc) {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();

        Item selectedItem = null;

        for (Item item : inventory) {
            if (item.id == id) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            System.out.println("Item not found!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        if (qty > selectedItem.quantity) {
            System.out.println("Insufficient stock!");
            return;
        }

        double total = selectedItem.price * qty;
        selectedItem.quantity -= qty;

        System.out.println("Total Bill Amount: ₹" + total);
    }
}
