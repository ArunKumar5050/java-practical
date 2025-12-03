//Abstract class with multiple abstract method 
abstract class Vehicle {
    String brand;
    Vehicle(String brand){
        this.brand = brand;
    }
    abstract void startEngine();
    abstract void stopEngine();

    void displayInfo(){
        System.out.println("Brand: " + brand);
    }
}



class Car extends Vehicle {
    Car(String brand){
        super(brand);
    }
    @Override
    void startEngine(){
        System.out.println("Car engine started");
    }
    @Override
    void stopEngine(){
        System.out.println("Car engine stopped");
    }
}

public class AbstractThree {
    public static void main(String[] args) {
        Vehicle v = new Car("Toyota");
        v.displayInfo();

        v.startEngine();
        v.stopEngine();
    }
}