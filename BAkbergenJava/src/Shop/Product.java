package Shop;

public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product() {
        this.name = "Item";
        this.price = 0;
        this.quantity = 0;
    }

    public Product(String name, double price, int quantity) {
        this.name = name;
        setPrice(price);
        setQuantity(quantity);
    }

    public double getTotalValue() { return this.price * this.quantity; }
    public void restock(int amount) { if (amount > 0) this.quantity += amount; }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return this.price; }
    public void setPrice(double price) { if (price >= 0) this.price = price; }
    public int getQuantity() { return this.quantity; }
    public void setQuantity(int quantity) { if (quantity >= 0) this.quantity = quantity; }
}
