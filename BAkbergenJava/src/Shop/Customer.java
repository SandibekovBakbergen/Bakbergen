package Shop;

public class Customer {
    private String name;
    private int age;
    private double balance;

    public Customer() {
        this.name = "Guest";
        this.age = 18;
        this.balance = 0;
    }

    public Customer(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        setBalance(balance);
    }

    public boolean buyProduct(double price) {
        if (price >= 0 && this.balance >= price) {
            this.balance -= price;
            return true;
        }
        return false;
    }

    public void addMoney(double amount) { if (amount > 0) this.balance += amount; }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return this.age; }
    public void setAge(int age) { if (age > 0) this.age = age; }
    public double getBalance() { return this.balance; }
    public void setBalance(double balance) { if (balance >= 0) this.balance = balance; }
}

