public class Dish {
    private String name;
    private double price;
    private int prepTime; // in minutes

    public Dish(String name, double price, int prepTime) {
        this.name = name;
        this.price = price;
        this.prepTime = prepTime;
    }

    // Encapsulation
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getPrepTime() { return prepTime; }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}
