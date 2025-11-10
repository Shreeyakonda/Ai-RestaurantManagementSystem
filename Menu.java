import java.util.*;

public class Menu {
    private List<Dish> dishes = new ArrayList<>();

    public void addDish(Dish dish) {
        dishes.add(dish);
    }

    public Dish getDishByName(String name) {
        for (Dish d : dishes) {
            if (d.getName().equalsIgnoreCase(name))
                return d;
        }
        return null;
    }

    public void displayMenu() {
        System.out.println("---- MENU ----");
        for (Dish d : dishes) {
            System.out.println(d.getName() + " - $" + d.getPrice());
        }
    }

    public List<Dish> getDishes() {
        return dishes;
    }
}
