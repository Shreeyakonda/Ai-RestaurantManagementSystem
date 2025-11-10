import java.util.*;

public class Order {
    private Customer customer;
    private List<Dish> dishes = new ArrayList<>();
    private double total;

    public Order(Customer customer) {
        this.customer = customer;
    }

    public void addDish(Dish dish) {
        dishes.add(dish);
        total += dish.getPrice();
    }

    public Customer getCustomer() { return customer; }
    public List<Dish> getDishList() { return dishes; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Order for " + customer.getName() + ": " + dishes + " | Total: $" + total;
    }
}
