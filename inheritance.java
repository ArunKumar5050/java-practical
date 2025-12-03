// Person.java
class Person {
    String name;
    int age;

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}


// Student.java
class Student extends Person {
    double grade;

    @Override
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", grade: " + grade);
    }
}

public class inheritance {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Alice";
        s.age = 20;
        s.grade = 88.5;
        s.displayInfo();
    }
}

