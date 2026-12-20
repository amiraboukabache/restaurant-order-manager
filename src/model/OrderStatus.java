package model;

public enum OrderStatus {
    ORDERED, PREPARING, READY, SERVED, PAID;

    public OrderStatus next() {
        return ordinal() < values().length - 1 ? values()[ordinal() + 1] : null;
    }
}
