class Employee {
    private double salary;

    void setSalary(double s) {
        salary = s;
    }

    double getSalary() {
        return salary;
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setSalary(50000);  // Correct method call
        System.out.println("Salary = " + e.getSalary());
    }
}
