 //constructor is a special method which are created automatically when we initialize the class
    //it depend on us weather to call them or not, but they are there
    //they have the same name as the class name
    // they exist in the diffrent varities such as default parametrized , copy etc.

public class constructor {
   
    public static void main(String[] args) {
        Student s1 = new Student("John", 20, 90.0);
        Student s2 = new Student("Jane", 21, 95.0);

        s1.displayInfo();
        s2.displayInfo();
    }
    
}

class Student{
    String name;
    int age;
    double grade;

    //creating a constructor here
    //constructor name is always the same as the class name
    //constructor
    Student(String name, int age, double grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}
