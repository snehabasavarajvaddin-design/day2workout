class Product {
    private String name;
    private double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }
}

public class MainProduct {
    public static void main(String[] args) {
        Product p = new Product("Mobile", 20000);
        System.out.println(p.getName());
        System.out.println(p.getPrice());
    }
}
