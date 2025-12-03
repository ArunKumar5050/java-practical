
public class ArrayObject {
    public static void main(String[] args) {
        MyStudent[] students = new MyStudent[3];
        students[0] = new MyStudent("John", 20, 90.0);
        students[1] = new MyStudent("Jane", 21, 95.0);
        students[2] = new MyStudent("Jim", 22, 92.0);
        
        for(MyStudent s : students){
            s.displayInfo();
            System.out.println("--------------------------------------------");
            
        }
    }
    
}

class MyStudent{
    String name;
    int age;
    double grade;

    MyStudent(String n, int a, double g){
        name = n;
        age = a;
        grade = g;

    }

    void displayInfo(){        
        System.out.println("Name: " + name + " Age: " + age + " Grade: " + grade);
    }
    


}
