
package controller;

import model.order.Order;
import view.OrderView;


public class OrderController {


    private Order model;
    private OrderView view;

    public OrderController(Order model, OrderView view) {
        this.model = model;
        this.view = view;
    }

    public void updateOrderStatus(String status) {
        model.setStatus(status);
    }

    public void displayOrder() {
        view.printOrderDetails(model);
    }
}
    

