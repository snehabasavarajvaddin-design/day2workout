class Student{
    Student(){
        System.out.println(" 1 Class Working");
    }
    Student(double a){
        System.out.println(" 2 Class Working");
    }
    Student(int a,int b){
        System.out.println(" 3 Class Working");
    }
}

 class Overloading{
        public static void main(String[] args){
            Student S1 = new Student();
            Student S2 = new Student(1.0);
            Student S3 = new Student(10,20);
        }
    }