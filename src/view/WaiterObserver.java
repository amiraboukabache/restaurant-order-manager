package view;

import model.Order;
import model.OrderObserver;
import model.OrderStatus;

/** Observer: the waiter only cares when an order is READY to be brought. */
public class WaiterObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        if (order.getStatus() == OrderStatus.READY) {
            System.out.printf(">> [WAITER] Bring order #%d to table %d%n",
                    order.getId(), order.getTableNumber());
        }
    }
}
