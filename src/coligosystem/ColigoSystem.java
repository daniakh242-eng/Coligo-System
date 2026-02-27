
package coligosystem;

import controller.OrderController;
import model.order;
import view.OrderView;

public class ColigoSystem {

    public static void main(String[] args) {

        order outer = new order();

        order.Order orderObj = outer.new Order(
                101,
                "Ahmed Ali",
                "Processing",
                75.50,
                "Gaza City"
        );

        OrderView view = new OrderView();
        OrderController controller = new OrderController(orderObj, view);

        controller.displayOrder();

        controller.updateOrderStatus("On Delivery");

        System.out.println("\nAfter Update:");
        controller.displayOrder();
    }
}