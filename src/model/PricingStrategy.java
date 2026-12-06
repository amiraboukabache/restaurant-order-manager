package model;

/** Strategy pattern: one way of computing the final price from the subtotal. */
public interface PricingStrategy {
    double apply(double subtotal);
    String getName();
}
