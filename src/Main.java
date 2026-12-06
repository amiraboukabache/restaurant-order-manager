import controller.OrderController;
import model.OrderManager;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        new OrderController(new OrderManager(), new ConsoleView()).start();
    }
}
