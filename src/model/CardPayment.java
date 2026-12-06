package model;

public class CardPayment implements PaymentStrategy {
    @Override
    public double pay(double total, double amountGiven) { return 0; }
    @Override public String getName() { return "Card"; }
}
