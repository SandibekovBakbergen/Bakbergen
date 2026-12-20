package Shop;

public class Shop {
    private String name;
    private String city;
    private boolean isOpen;
    private static int shopCount = 0;

    public Shop() {
        this.name = "Shop";
        this.city = "Unknown";
        this.isOpen = false;
        shopCount++;
    }

    public Shop(String name, String city, boolean isOpen) {
        this.name = name;
        this.city = city;
        this.isOpen = isOpen;
        shopCount++;
    }

    public boolean checkStatus() { return this.isOpen; }
    public void openShop() { this.isOpen = true; }
    public static int showShopCount() { return shopCount; }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return this.city; }
    public void setCity(String city) { this.city = city; }
    public boolean isOpen() { return this.isOpen; }
    public void setOpen(boolean isOpen) { this.isOpen = isOpen; }
}

