// final : prevent the  modification 
// a) final calss : cannot be extended
// b) final method : cannot be overridden
// c) final variable : value cannot be changed


final class vehical{
    final String brand = "Toyota";
    void describe(){
        System.out.println("This is a vehical of brand: " + brand);
    }
}

class Car extends Vehicle{
    String model;
    Car(String model){
        this.model = model;
    }
}