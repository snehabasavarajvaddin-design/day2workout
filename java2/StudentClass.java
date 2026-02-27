class Student {
    String name;
    int rollNo;
    double marks;
}
public class StudentClass {
    public static void main(String[] args){
        Student s = new Student();
        s.name = "XYZ";
        s.rollNo = 101;
        s.marks = 85;
        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.rollNo);
        System.out.println("Marks: " + s.marks);
    }
}