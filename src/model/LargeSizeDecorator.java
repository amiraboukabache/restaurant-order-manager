package model;

/** Concrete decorator: adds "large size" for 2.00. */
public class LargeSizeDecorator extends ItemDecorator {
    public LargeSizeDecorator(MenuItem item) { super(item); }

    @Override public String getName()  { return item.getName() + " + large size"; }
    @Override public double getPrice() { return item.getPrice() + 2.00; }
}
