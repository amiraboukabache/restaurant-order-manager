package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private int id;
    private final int tableNumber;
    private final String customerName;
    private final List<MenuItem> items;
    private OrderStatus status = OrderStatus.ORDERED;

    Order(OrderBuilder b) {
        this.tableNumber = b.getTableNumber();
        this.customerName = b.getCustomerName();
        this.items = new ArrayList<>(b.getItems());
    }

    void setId(int id) { this.id = id; }
    void setStatus(OrderStatus s) { this.status = s; }

    public int getId() { return id; }
    public int getTableNumber() { return tableNumber; }
    public String getCustomerName() { return customerName; }
    public OrderStatus getStatus() { return status; }
    public List<MenuItem> getItems() { return Collections.unmodifiableList(items); }

    public double getTotal() {
        double total = 0;
        for (MenuItem i : items) total += i.getPrice();
        return total;
    }
}