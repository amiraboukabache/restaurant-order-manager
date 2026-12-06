# Restaurant Order Manager (MVC + Builder, Decorator, Observer, Strategy)

Compile and run (Java 14+):

    mkdir out
    javac -d out src/Main.java src/model/*.java src/view/*.java src/controller/*.java
    java -cp out Main

| Pattern   | Type       | Classes |
|-----------|------------|---------|
| Builder   | Creational | OrderBuilder, Order |
| Decorator | Structural | MenuItem, Pizza/Burger/Drink, ItemDecorator, ExtraCheese/ExtraSauce/LargeSize |
| Observer  | Behavioral | OrderManager (subject), OrderObserver, ChefObserver, WaiterObserver, ClientObserver |
| Strategy  | Behavioral | PricingStrategy, NoDiscount, HappyHourDiscount, StudentDiscount (used by Order) |
