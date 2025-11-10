import java.util.*;

public class Main {
    public static void main(String[] args) {
        // --- Menu Setup ---
        Menu menu = new Menu();
        menu.addDish(new Dish("Pasta", 12.5, 15));
        menu.addDish(new Dish("Burger", 8.0, 10));
        menu.addDish(new Dish("Pizza", 14.0, 20));
        menu.addDish(new Dish("Salad", 7.5, 5));
        menu.displayMenu();

        // --- Staff Setup ---
        List<Chef> chefs = List.of(new Chef("Gordon", 1), new Chef("Ramsay", 2));
        List<Waiter> waiters = List.of(new Waiter("Alice", 101), new Waiter("Bob", 102));
        AIManager ai = new AIManager(chefs, waiters);

        // --- AI Suggestion ---
        ai.suggestPopularDish(menu);

        // --- Customer Simulation ---
        Customer c1 = new Customer("Shreeya", 501);
        c1.performTask();
        c1.placeOrder(menu, "Pizza", "Salad");

        Chef chef = ai.assignChef();
        if (chef != null) chef.cook(c1.getOrder());

        Waiter waiter = ai.assignWaiter();
        waiter.serveOrder(c1.getOrder());

        System.out.println("\n✅ Final Bill: $" + c1.getOrder().getTotal());
        System.out.println("🍽️ Thank you for visiting AI-Restaurant!");
    }
}
