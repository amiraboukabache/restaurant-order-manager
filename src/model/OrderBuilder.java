package model;

import java.util.ArrayList;
import java.util.List;

/** Builder pattern: builds an Order step by step. */
public class OrderBuilder {
    private int tableNumber;
    private String customerName = "Guest";
    private final List<MenuItem> items = new ArrayList<>();
   

    public OrderBuilder table(int n) { this.tableNumber = n; return this; }
    public OrderBuilder customer(String name) { this.customerName = name; return this; }
    public OrderBuilder addItem(MenuItem item) { this.items.add(item); return this; }
 

    public Order build() {
        if (tableNumber <= 0) throw new IllegalStateException("Table number must be positive.");
        if (items.isEmpty()) throw new IllegalStateException("An order needs at least one item.");
        return new Order(this);
    }

    int getTableNumber() { return tableNumber; }
    String getCustomerName() { return customerName; }
    List<MenuItem> getItems() { return items; }
    
}
