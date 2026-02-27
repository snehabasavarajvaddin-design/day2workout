class Person {
    private int age;

    void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    int getAge() {
        return age;
    }
}

public class MainPerson {
    public static void main(String[] args) {
        Person p = new Person();
        p.setAge(-5);  // invalid, will be set to 0
        System.out.println("Age = " + p.getAge());
    }
}
