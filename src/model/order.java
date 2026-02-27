
package model;

public class order {

public class Order {
    private int orderId;
    private String customerName;
    private String status;
    private double totalAmount;
    private String address;

    public Order(int orderId, String customerName, String status,
                 double totalAmount, String address) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.status = status;
        this.totalAmount = totalAmount;
        this.address = address;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getAddress() {
        return address;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
    
}
