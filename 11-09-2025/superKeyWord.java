 // super keyword works for the child class only
 //jab bhi aapko parent class ka element like variable, method etc. access karna ho to aap super keyword ka use kar sakte ho.
 //super keword ke liye class hona mandatory hai.

 class car{
    String name;
    int year;
    int model;
    String brand;
    car(String name, int year, int model, String brand){
        this.name = name;
        this.year = year;
        this.model = model;
        this.brand = brand;
    }
    void display(){
        System.out.println("Car name: " + name + " Year of manufacture: " + year + " Model: " + model + " Brand: " + brand);
    }
 }
 //creating child class
 class MyCar extends car{
    int price;
    MyCar(String name, int year, int model, String brand, int price){
        super(name, year, model, brand);
        this.price = price;
    }
    void display(){
        super.display();
        System.out.println("Price: " + price);
    }

}
public class superKeyWord {


public static void main(String[] args) {
    MyCar car1 = new MyCar("Audi", 2020, 2020, "Audi AG", 6000000);
    car1.display();


}}