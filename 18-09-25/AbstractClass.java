abstract class shape {
    String color;
    shape(String color) {
        this.color = color;
    }

    // this is the absteraction method jisko declare karke leave kar diya
    abstract double area();

    // concrate mewthod -  simply regular method ko hi concrate method kehte hai
    void display() {
        System.out.println("Color: " + color);
    }
}

class circle extends shape {
    double radius;

    circle(String color, double radius) {
        super(color);
        this.radius = radius;   
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        shape s = new circle("Red", 5.0);
        System.out.println("Area: " + s.area());
    }
}