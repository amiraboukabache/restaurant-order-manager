package model;

/** Concrete decorator: adds "extra sauce" for 0.80. */
public class ExtraSauceDecorator extends ItemDecorator {
    public ExtraSauceDecorator(MenuItem item) { super(item); }

    @Override public String getName()  { return item.getName() + " + extra sauce"; }
    @Override public double getPrice() { return item.getPrice() + 0.80; }
}
