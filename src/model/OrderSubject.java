package model;

import java.util.ArrayList;
import java.util.List;

public abstract class OrderSubject {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void attach(OrderObserver o) { observers.add(o); }
    public void detach(OrderObserver o) { observers.remove(o); }

    protected void notifyObservers(Order order) {
        for (OrderObserver o : List.copyOf(observers)) o.update(order);
    }
}