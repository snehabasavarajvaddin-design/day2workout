class Laptop {
    String brand;
    int ram;
    double price;

    Laptop(String brand, int ram, double price) {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand + ", RAM: " + ram + "GB, Price: " + price);
    }
}

public class MainLaptop {
    public static void main(String[] args) {
        Laptop l = new Laptop("Dell", 16, 75000);
        l.displayDetails();
    }
}
