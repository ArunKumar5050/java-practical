import java.lang.reflect.*;

class Student{
    private String name;

    //private constructor 
    private Student(String name){
        this.name = name;
    }
    public void showName(){
        System.out.println("Student name: " + name);
    }
}

public class ReflectionExample {
    public static void main(String[] args) throws Exception {
        // load the class
        Class<?> cls = Student.class;
        
        // get the private constructor
        Constructor<?> constructor = cls.getDeclaredConstructor(String.class);
        constructor.setAccessible(true); // make it accessible
        //create pobject using instance
        Student s1 = (Student) constructor.newInstance("lakshya");
        s1.showName();

    }
}