//creating a base class Animal
class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

//creating two child classes Dog and Cat that extend Animal
class Dog extends Animal {
    @Override
    //jo bhi keyword @ se start hota hai wo annotation hota hai
    void makeSound() {
        System.out.println("Bark"); 
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow");
    }
}

public class poly {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Animal();
        
        a1.makeSound(); // Outputs: Bark
        a2.makeSound(); // Outputs: Meow
        a3.makeSound(); // Outputs: Animal sound
    }
}