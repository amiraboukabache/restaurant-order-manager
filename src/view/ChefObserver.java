package view;

import model.Order;
import model.OrderObserver;
import model.OrderStatus;

/** Observer: the chef only cares about NEW orders. */
public class ChefObserver implements OrderObserver {
    @Override
    public void update(Order order) {
        if (order.getStatus() == OrderStatus.ORDERED) {
            System.out.printf(">> [CHEF]   New order #%d to cook (table %d):%n",
                    order.getId(), order.getTableNumber());
            order.getItems().forEach(i -> System.out.println("            - " + i.getName()));
        }
    }
}
