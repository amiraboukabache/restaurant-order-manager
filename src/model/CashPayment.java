package model;

public class CashPayment implements PaymentStrategy {
    @Override
    public double pay(double total, double amountGiven) {
        if (amountGiven < total)
            throw new IllegalArgumentException(
                String.format("Not enough cash: %.2f given, %.2f due.", amountGiven, total));
        return amountGiven - total;
    }
    @Override public String getName() { return "Cash"; }
}
