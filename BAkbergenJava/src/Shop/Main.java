//Client code for Shop assignment:tests Product, Customer, and Shop classes.
package Shop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Product p1 = new Product();
        System.out.print("Product name: ");
        p1.setName(input.nextLine());
        System.out.print("Quantity: ");
        p1.setQuantity(input.nextInt());

        Product p2 = new Product("Milk", 750, 5);
        Product p3 = new Product("Bread", 210, 0);

        System.out.println("Before: " + p2.getName() + " " + p2.getPrice());
        p2.setPrice(700);
        p3.restock(10);
        System.out.println("After: " + p2.getName() + " " + p2.getPrice());

        Product[] products = {p1, p2, p3};
        for (Product p : products) {
            System.out.println(p.getName() + " " + p.getPrice() + " " + p.getQuantity());
        }

        Customer c1 = new Customer();
        Customer c2 = new Customer("Bakbergen", 18, 20000);
        c2.addMoney(5000);
        System.out.println(c2.getName() + " can buy 15000: " + c2.buyProduct(15000));
        System.out.println("Balance: " + c2.getBalance());

        Shop s1 = new Shop();
        Shop s2 = new Shop("My Shop", "Astana", true);
        s1.openShop();
        System.out.println("s1 open: " + s1.checkStatus());
        System.out.println("s2 name: " + s2.getName());
        System.out.println("Total shops: " + Shop.showShopCount());
    }
}
