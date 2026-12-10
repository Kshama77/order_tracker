package com.kshama.ordertracker;

import java.util.ArrayList;

public class OrderManager {
    private ArrayList<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public void addOrder(String customerName, String productName, int quantity) {
        Order order = new Order(nextOrderId, customerName, productName, quantity);
        orders.add(order);
        System.out.println("Order added successfully. Order ID: " + nextOrderId);
        nextOrderId++;
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n--- All Orders ---");
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    public void updateOrderStatus(int orderId, String newStatus) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found.");
            return;
        }
        order.setStatus(newStatus);
        System.out.println("Order status updated successfully.");
    }

    public void searchOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found.");
        } else {
            System.out.println(order);
        }
    }

    public void deleteOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found.");
        } else {
            orders.remove(order);
            System.out.println("Order deleted successfully.");
        }
    }

    private Order findOrder(int orderId) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                return order;
            }
        }
        return null;
    }
}
