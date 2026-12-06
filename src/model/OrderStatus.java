package model;

public enum OrderStatus {
    ORDERED, PREPARING, READY, SERVED, PAID;

    /** @return the next status, or null if this is the last one. */
    public OrderStatus next() {
        return ordinal() < values().length - 1 ? values()[ordinal() + 1] : null;
    }
}
