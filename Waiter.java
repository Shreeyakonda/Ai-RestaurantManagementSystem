public class Waiter extends Person {
    public Waiter(String name, int id) {
        super(name, id);
    }

    @Override
    public void performTask() {
        System.out.println(getName() + " is serving food.");
    }

    public void serveOrder(Order order) {
        System.out.println(getName() + " served " + order.getCustomer().getName() + " their order.");
    }
}
