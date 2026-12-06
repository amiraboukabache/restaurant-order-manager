package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Observer pattern: the Subject. Holds the business logic for orders. */
public class OrderManager {
    private final List<Order> orders = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private int nextId = 1;

    public void addObserver(OrderObserver o) { observers.add(o); }
    public void removeObserver(OrderObserver o) { observers.remove(o); }

    public void notifyObservers(Order order) {
        for (OrderObserver o : observers) o.update(order);
    }

    public Order addOrder(Order order) {
        order.setId(nextId++);
        orders.add(order);
        notifyObservers(order);
        return order;
    }

    /** Moves the order to the next status. Returns false if it is already SERVED. */
    public boolean advanceStatus(int id) {
        Order order = findById(id);
        OrderStatus next = order.getStatus().next();
        if (next == null || next == OrderStatus.PAID) return false;
        order.setStatus(next);
        notifyObservers(order);
        return true;
    }

    public Order findById(int id) {
        for (Order o : orders) if (o.getId() == id) return o;
        throw new IllegalArgumentException("No order with id " + id);
    }

    public List<Order> getOrders() { return Collections.unmodifiableList(orders); }
    
    
    public double payOrder(int id, PaymentStrategy strategy, double amountGiven) {
        Order order = findById(id);
        if (order.getStatus() != OrderStatus.SERVED)
            throw new IllegalStateException("Only SERVED orders can be paid.");
        double change = strategy.pay(order.getTotal(), amountGiven);
        order.setStatus(OrderStatus.PAID);
        notifyObservers(order);
        return change;
    }
}
