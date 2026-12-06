package model;

/** Observer pattern: implemented by anyone who wants to be told about order changes. */
public interface OrderObserver {
    void update(Order order);
}
