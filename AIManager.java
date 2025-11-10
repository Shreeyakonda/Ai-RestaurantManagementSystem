import java.util.*;

public class AIManager {
    private List<Chef> chefs;
    private List<Waiter> waiters;

    public AIManager(List<Chef> chefs, List<Waiter> waiters) {
        this.chefs = chefs;
        this.waiters = waiters;
    }

    public Chef assignChef() {
        for (Chef chef : chefs) {
            if (!chef.isBusy()) {
                System.out.println("🤖 AI assigned " + chef.getName() + " to the new order.");
                return chef;
            }
        }
        System.out.println("⚠️ All chefs are busy. Please wait...");
        return null;
    }

    public Waiter assignWaiter() {
        Random rand = new Random();
        Waiter w = waiters.get(rand.nextInt(waiters.size()));
        System.out.println("🤖 AI assigned waiter " + w.getName());
        return w;
    }

    public void suggestPopularDish(Menu menu) {
        System.out.println("🤖 Suggestion: " + menu.getDishes().get(0).getName() + " is very popular today!");
    }
}
