public class Customer extends Person {
    private Order order;

    public Customer(String name, int id) {
        super(name, id);
    }

    @Override
    public void performTask() {
        System.out.println(getName() + " is placing an order.");
    }

    public void placeOrder(Menu menu, String... dishNames) {
        order = new Order(this);
        for (String dish : dishNames) {
            Dish d = menu.getDishByName(dish);
            if (d != null) {
                order.addDish(d);
            } else {
                System.out.println("❌ Dish not found: " + dish);
            }
        }
        System.out.println(getName() + " ordered: " + order.getDishList());
    }

    public Order getOrder() { return order; }
}
