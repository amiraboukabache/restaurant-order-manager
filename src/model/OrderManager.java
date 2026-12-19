package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Observer pattern: the ConcreteSubject. Holds the business logic for orders. */
public class OrderManager extends OrderSubject {
    private final List<Order> orders = new ArrayList<>();
    private int nextId = 1;

    public Order addOrder(Order order) {
        order.setId(nextId++);
        orders.add(order);
        notifyObservers(order);
        return order;
    }

    /** Moves the order to the next status (up to SERVED). PAID is reached only by payOrder(). */
    public boolean advanceStatus(int id) {
        Order order = findById(id);
        OrderStatus next = order.getStatus().next();
        if (next == null || next == OrderStatus.PAID) return false;
        order.setStatus(next);
        notifyObservers(order);
        return true;
    }

    /** Pays a SERVED order with the given strategy. Returns the change to give back. */
    public double payOrder(int id, PaymentStrategy strategy, double amountGiven) {
        Order order = findById(id);
        if (order.getStatus() != OrderStatus.SERVED)
            throw new IllegalStateException("Only SERVED orders can be paid.");
        double change = strategy.pay(order.getTotal(), amountGiven);
        order.setStatus(OrderStatus.PAID);
        notifyObservers(order);
        return change;
    }

    public Order findById(int id) {
        for (Order o : orders) if (o.getId() == id) return o;
        throw new IllegalArgumentException("No order with id " + id);
    }

    public List<Order> getOrders() { return Collections.unmodifiableList(orders); }
}