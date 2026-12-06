package model;

/** Concrete component (Decorator pattern). */
public class Burger implements MenuItem {
    @Override public String getName()  { return "Burger"; }
    @Override public double getPrice() { return 6.50; }
}
