package model;

/** Concrete decorator: adds "extra cheese" for 1.50. */
public class ExtraCheeseDecorator extends ItemDecorator {
    public ExtraCheeseDecorator(MenuItem item) { super(item); }

    @Override public String getName()  { return item.getName() + " + extra cheese"; }
    @Override public double getPrice() { return item.getPrice() + 1.50; }
}
