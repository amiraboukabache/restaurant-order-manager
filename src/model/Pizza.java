package model;

/** Concrete component (Decorator pattern). */
public class Pizza implements MenuItem {
    @Override public String getName()  { return "Pizza"; }
    @Override public double getPrice() { return 8.00; }
}
