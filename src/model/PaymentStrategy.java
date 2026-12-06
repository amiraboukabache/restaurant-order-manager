package model;

public interface PaymentStrategy {
    double pay(double total, double amountGiven);   // returns the change
    String getName();
}
