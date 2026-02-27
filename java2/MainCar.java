class Car {
    private int speed;

    void setSpeed(int s) {
        if (s >= 0)
            speed = s;
        else
            speed = 0;
    }

    int getSpeed() {
        return speed;
    }
}

public class MainCar {
    public static void main(String[] args) {
        Car c = new Car();
        c.setSpeed(-50);  // Negative speed will be reset to 0
        System.out.println("Speed = " + c.getSpeed());
    }
}
