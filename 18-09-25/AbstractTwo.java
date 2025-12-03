abstract class Animal {
    abstract void makeSound();
}
abstract class Mammle extends Animal {
    void breathe() {
        System.out.println("Mammal is breathing");
    }
}

class Dog extends Mammle {
    @Override
    void makeSound() {
        System.out.println("Woof");
    }
}
public class AbstractTwo{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.breathe();
        d.makeSound();
    }
}
