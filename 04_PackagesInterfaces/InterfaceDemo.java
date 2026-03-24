// Demonstrating Defining, Implementing, Applying, and Extending Interfaces

// 1. Defining an Interface
interface Animal {
    // Abstract method (public and abstract by default)
    void eat();
    void sound();
}

interface Mammel {
    void walk();
}

// 2. Extending Interfaces
// Interfaces can extend other interfaces
interface Pet extends Animal, Mammel {
    void play();
}

// 3. Implementing an Interface
class Dog implements Pet {
    // Implementing the methods from Animal (inherited by Pet)
    @Override
    public void eat() {
        System.out.println("Dog eats bones.");
    }
    
    @Override
    public void sound() {
        System.out.println("Dog barks.");
    }

    // Implementing the method from Pet
    @Override
    public void play() {
        System.out.println("Dog plays fetch.");
    }

    // Implementing the method from Mammel
    @Override
    public void walk() {
        System.out.println("Dog Walks");
    }
}

// 4. Applying Interfaces
// An interface can be used as a reference type to refer to any object that implements it
public class InterfaceDemo {
    public static void main(String[] args) {
        System.out.println("--- Using Pet Interface Reference ---");
        Pet myPet = new Dog(); // Interface reference pointing to a class object
        
        myPet.eat();
        myPet.sound();
        myPet.play();
        myPet.walk();
    }
}
