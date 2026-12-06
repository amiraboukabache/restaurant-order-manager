package view;

import model.Order;
import model.OrderObserver;
import model.OrderStatus;

/** Observer: the client is informed when cooking starts and when the order is ready. */
public class ClientObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        OrderStatus s = order.getStatus();
        if (s == OrderStatus.PREPARING) {
            System.out.printf(">> [CLIENT] %s, your order #%d is being prepared.%n",
                    order.getCustomerName(), order.getId());
        } else if (s == OrderStatus.READY) {
            System.out.printf(">> [CLIENT] %s, your order #%d is ready!%n",
                    order.getCustomerName(), order.getId());
        }
    }
}
