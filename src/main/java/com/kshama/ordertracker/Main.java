package com.kshama.ordertracker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderManager manager = new OrderManager();
        boolean running = true;

        System.out.println("================================");
        System.out.println("       ORDER TRACKER");
        System.out.println("================================");

        while (running) {
            System.out.println("\n1. Add Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Update Order Status");
            System.out.println("4. Search Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    System.out.print("Customer name: ");
                    String customer = scanner.nextLine();
                    System.out.print("Product name: ");
                    String product = scanner.nextLine();
                    System.out.print("Quantity: ");
                    int quantity = readInt(scanner);
                    if (customer.isBlank() || product.isBlank() || quantity <= 0) {
                        System.out.println("Please enter valid customer, product, and quantity.");
                    } else {
                        manager.addOrder(customer, product, quantity);
                    }
                    break;
                case 2:
                    manager.viewOrders();
                    break;
                case 3:
                    System.out.print("Enter order ID: ");
                    int updateId = readInt(scanner);
                    System.out.println("Status options: Pending, Processing, Shipped, Delivered, Cancelled");
                    System.out.print("New status: ");
                    String status = scanner.nextLine().trim();
                    if (isValidStatus(status)) {
                        manager.updateOrderStatus(updateId, capitalize(status));
                    } else {
                        System.out.println("Invalid status. Please choose one of the listed options.");
                    }
                    break;
                case 4:
                    System.out.print("Enter order ID to search: ");
                    manager.searchOrder(readInt(scanner));
                    break;
                case 5:
                    System.out.print("Enter order ID to delete: ");
                    manager.deleteOrder(readInt(scanner));
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Order Tracker!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a number: ");
            scanner.nextLine();
        }
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }

    private static boolean isValidStatus(String status) {
        return status.equalsIgnoreCase("Pending")
                || status.equalsIgnoreCase("Processing")
                || status.equalsIgnoreCase("Shipped")
                || status.equalsIgnoreCase("Delivered")
                || status.equalsIgnoreCase("Cancelled");
    }

    private static String capitalize(String status) {
        return status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase();
    }
}
