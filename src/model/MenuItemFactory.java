package model;

/** Simple Factory: creates a base menu item from its name. */
public class MenuItemFactory {

    private MenuItemFactory() { }   // no instances needed

    public static MenuItem create(String type) {
        return switch (type.toLowerCase()) {
            case "pizza"  -> new Pizza();
            case "burger" -> new Burger();
            case "drink"  -> new Drink();
            default -> throw new IllegalArgumentException("Unknown item: " + type);
        };
    }
}
