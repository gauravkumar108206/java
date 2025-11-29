package Hw;

class Student {
    String name;
    int age;

    // Non-static method
    void displayDetails(){
        System.out.println("Name: " + name + " Age: " + age);
    }
}

public class TestStudents{
    public static void main(String[] args) {
       Student s1 = new Student(); // object created
       s1.name = "Gaurav";
       s1.age = 20;

       s1.displayDetails(); // calling non-static method

    }
}
