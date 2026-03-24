// Demonstrating Multilevel Hierarchy and Method Overriding

// 1. Base Class (Top Level)
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
    
    void move() {
        System.out.println("This animal moves.");
    }
}

// 2. Child Class (First Level Hierarchy)
// Inherits from Animal using the 'extends' keyword
class Dog extends Animal {
    
    // Method Overriding: Changing the behavior of a method defined in the parent class
    @Override
    void move() {
        System.out.println("The dog runs on four legs.");
    }
    
    // A method unique to this class
    void bark() {
        System.out.println("The dog barks: Woof!");
    }
}

// 3. Grandchild Class (Multilevel Hierarchy)
// Inherits from Dog, which in turn inherits from Animal
class Puppy extends Dog {
    
    // A method unique to this class
    void weep() {
        System.out.println("The puppy weeps: whimpers.");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("--- Animal Object ---");
        Animal animal = new Animal();
        animal.eat();
        animal.move();

        System.out.println("\n--- Dog Object ---");
        Dog dog = new Dog();
        dog.eat();  // Inherited from Animal
        dog.move(); // Overridden in Dog
        dog.bark(); // Specific to Dog

        System.out.println("\n--- Puppy Object ---");
        Puppy puppy = new Puppy();
        puppy.eat();  // Inherited from Animal via Dog
        puppy.move(); // Uses the overridden move() from Dog
        puppy.bark(); // Inherited from Dog
        puppy.weep(); // Specific to Puppy
    }
}
