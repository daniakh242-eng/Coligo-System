
package view;

import model.order.Order;

public class OrderView {

    public void printOrderDetails(Order order) {
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer Name: " + order.getCustomerName());
        System.out.println("Order Status: " + order.getStatus());
        System.out.println("Total Amount: " + order.getTotalAmount());
        System.out.println("Delivery Address: " + order.getAddress());
    }
}
