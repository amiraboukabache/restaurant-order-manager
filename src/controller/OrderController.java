package controller;

import model.*;
import view.*;

/** The Controller: connects the view and the model. */
public class OrderController {
    private final OrderManager manager;
    private final ConsoleView view;

    public OrderController(OrderManager manager, ConsoleView view) {
        this.manager = manager;
        this.view = view;
        // Observer pattern: register every observer once, at startup
        this.manager.addObserver(new ChefObserver());
        this.manager.addObserver(new WaiterObserver());
        this.manager.addObserver(new ClientObserver());
    }

    public void start() {
        int choice;
        do {
            view.showMenu();
            choice = view.readInt("Choice: ");
            try {
                switch (choice) {
                    case 1 -> handleCreateOrder();
                    case 2 -> handleAdvanceStatus();
                    case 3 -> handleShowTotal();
                    case 4 -> view.showOrders(manager.getOrders());
                    case 5 -> handlePay();
                    case 0 -> view.showMessage("Goodbye!");
                    default -> view.showMessage("Unknown choice.");
                }
            } catch (RuntimeException e) {
                view.showMessage("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    private void handleCreateOrder() {
        OrderBuilder builder = new OrderBuilder()
                .table(view.readInt("Table number: "))
                .customer(view.readString("Customer name: "));


        boolean more = true;
        while (more) {
            view.showBaseItems();
            MenuItem item = createBaseItem(view.readInt("  Choose item: "));
            if (item != null) {
                item = decorate(item);
                builder.addItem(item);
                view.showMessage("  Added: " + item.getName());
            }
            more = view.readString("Add another item? (y/n): ").equalsIgnoreCase("y");
        }
        manager.addOrder(builder.build()); // observers are notified here
    }


    private MenuItem createBaseItem(int choice) {
        String type = switch (choice) {
            case 1 -> "pizza";
            case 2 -> "burger";
            case 3 -> "drink";
            default -> null;
        };
        if (type == null) {
            view.showMessage("  Invalid item.");
            return null;
        }
        return MenuItemFactory.create(type);
    }

    private MenuItem decorate(MenuItem item) {
        while (true) {
            view.showExtras();
            int c = view.readInt("  Add extra: ");
            switch (c) {
                case 1 -> item = new ExtraCheeseDecorator(item);
                case 2 -> item = new ExtraSauceDecorator(item);
                case 3 -> item = new LargeSizeDecorator(item);
                case 0 -> { return item; }
                default -> view.showMessage("  Invalid extra.");
            }
        }
    }

    private void handleAdvanceStatus() {
        int id = view.readInt("Order id: ");
        if (!manager.advanceStatus(id)) view.showMessage("Order #" + id + " cannot advance further (SERVED orders are paid with option 5).");
    }

    private void handleShowTotal() {
        Order o = manager.findById(view.readInt("Order id: "));
        view.showMessage(String.format("Order #%d total: %.2f (%s)", o.getId(), o.getTotal()));
    }
    
    private void handlePay() {
        Order o = manager.findById(view.readInt("Order id: "));
        if (o.getStatus() != OrderStatus.SERVED) {
            view.showMessage(String.format("Order #%d cannot be paid now (status: %s).", o.getId(), o.getStatus()));
            return;
        }
        view.showMessage(String.format("Total to pay: %.2f", o.getTotal()));
        view.showPaymentOptions();
        int c = view.readInt("  Choose payment: ");

        PaymentStrategy strategy = switch (c) {
            case 1 -> new CashPayment();
            case 2 -> new CardPayment();
            default -> null;
        };
        if (strategy == null) {
            view.showMessage("  Invalid payment method.");
            return;
        }
        double given = (c == 1) ? view.readDouble("  Amount given: ") : 0;
        double change = manager.payOrder(o.getId(), strategy, given);
        view.showMessage(String.format("Order #%d paid by %s. Change: %.2f", o.getId(), strategy.getName(), change));
    }
    
    
    
}
