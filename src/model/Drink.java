package model;

/** Concrete component (Decorator pattern). */
public class Drink implements MenuItem {
    @Override public String getName()  { return "Drink"; }
    @Override public double getPrice() { return 2.00; }
}
