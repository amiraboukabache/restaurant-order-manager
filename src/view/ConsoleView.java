package view;

import model.MenuItem;
import model.Order;

import java.util.List;
import java.util.Scanner;

/** The View: console UI only (menus, input, display). */
public class ConsoleView {
    private final Scanner in = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n===== RESTAURANT ORDER MANAGER =====");
        System.out.println("1. Create an order");
        System.out.println("2. Advance an order's status");
        System.out.println("3. Show an order's total");
        System.out.println("4. List all orders");
        System.out.println("5. Pay an order");
        System.out.println("0. Exit");
    }

    public void showPaymentOptions() {
        System.out.println("  Payment: 1) Cash  2) Card");
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.hasNextLine() ? in.nextLine().trim().replace(',', '.') : "0";
            try { return Double.parseDouble(line); }
            catch (NumberFormatException e) { System.out.println("  Please enter an amount."); }
        }
    }
    
    public void showBaseItems() {
        System.out.println("  Base items: 1) Pizza  2) Burger  3) Drink");
    }

    public void showExtras() {
        System.out.println("  Extras: 1) Extra cheese  2) Extra sauce  3) Large size  0) Done");
    }

    public void showPricingOptions() {
        System.out.println("  Pricing: 1) Normal  2) Happy hour (-20%)  3) Student (-10%)");
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.hasNextLine() ? in.nextLine().trim() : "0";
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("  Please enter a number."); }
        }
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "";
    }

    public void showMessage(String msg) { System.out.println(msg); }

    public void showOrder(Order o) {
        System.out.printf("Order #%d | Table %d | %s | %s | %s%n",
                o.getId(), o.getTableNumber(), o.getCustomerName(),
                o.getStatus(), o.getPricingName());
        for (MenuItem i : o.getItems())
            System.out.printf("   - %-40s %6.2f%n", i.getName(), i.getPrice());
        System.out.printf("   Subtotal: %.2f   TOTAL: %.2f%n", o.getSubtotal(), o.getTotal());
    }

    public void showOrders(List<Order> orders) {
        if (orders.isEmpty()) { System.out.println("No orders yet."); return; }
        for (Order o : orders) showOrder(o);
    }
}
