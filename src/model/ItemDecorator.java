package model;

/** Decorator pattern: wraps a MenuItem and adds something to it. */
public abstract class ItemDecorator implements MenuItem {
    protected final MenuItem item;

    protected ItemDecorator(MenuItem item) {
        this.item = item;
    }

    @Override public String getName()  { return item.getName(); }
    @Override public double getPrice() { return item.getPrice(); }
}
