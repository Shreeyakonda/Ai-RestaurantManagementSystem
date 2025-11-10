public class Chef extends Person {
    private boolean busy;

    public Chef(String name, int id) {
        super(name, id);
        this.busy = false;
    }

    @Override
    public void performTask() {
        System.out.println(getName() + " is preparing food.");
    }

    public void cook(Order order) {
        busy = true;
        System.out.println(getName() + " is cooking " + order.getDishList());
        try {
            Thread.sleep(2000); // simulate cooking time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " finished cooking for " + order.getCustomer().getName());
        busy = false;
    }

    public boolean isBusy() { return busy; }
}
