//classes are always created outside the public class
//classes are always created inside the main method
//classes can have variables, methods, constructors, etc.
class Student{
    String name;
    int age;
    double grade;

    //it's a normal function inside the class
    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
           System.out.println("Grade: " + grade);
    }

}

public class classDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        //each object can access the variables and methods with the help of the dot operator
    

        s1.name = "John";
        s1.age = 20;
        s1.grade = 90.0;

        //creating 2nd object

        s2.name = "Jane";
        s2.age = 21;
        s2.grade = 95.0;

        s1.displayInfo();
        s2.displayInfo();
    }

}
