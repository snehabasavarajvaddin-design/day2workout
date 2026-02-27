class Book {
    String title;
    String author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }
}

public class MainBook {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "ABC", 300);
        Book b2 = new Book("OOP Concepts", "XYZ", 450);
        b1.display();
        b2.display();
    }
}
