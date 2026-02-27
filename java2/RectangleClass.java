class Rectangle {
    int length;
    int width;
    int area() {
        return length * width;
    }
}
public class RectangleClass {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.length = 10;
        r.width = 5;
        System.out.println("Area = " + r.area());
    }
}