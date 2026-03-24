// Demonstrating Constructors, 'this' keyword, and Overloading Constructors

class Student {
    String name;
    int age;

    // 1. Default Constructor
    // A constructor initializes an object immediately upon creation. It has the exact same name as the class.
    Student() {
        System.out.println("Default constructor called.");
        this.name = "Unknown";
        this.age = 0;
    }

    // 2. Parameterized Constructor & 'this' keyword
    // 'this' is a reference to the current object and is used to resolve ambiguity 
    // between instance variables and parameters with the same name.
    Student(String name, int age) {
        System.out.println("Parameterized constructor called for: " + name);
        this.name = name;
        this.age = age;
    }

    // 3. Overloading Constructors
    // Multiple constructors can exist if they have a different parameter list.
    Student(String name) {
        System.out.println("Overloaded constructor called for: " + name);
        this.name = name;
        this.age = 18; // Giving a default age when only the name is provided
    }

    void displayInfo() {
        System.out.println("Student -> Name: " + name + ", Age: " + age);
    }
}

public class ConstructorsDemo {
    public static void main(String[] args) {
        // Using the default constructor
        Student s1 = new Student();
        s1.displayInfo();

        System.out.println("-------------------------");

        // Using the parameterized constructor
        Student s2 = new Student("Alice", 20);
        s2.displayInfo();

        System.out.println("-------------------------");

        // Using the overloaded constructor
        Student s3 = new Student("Bob");
        s3.displayInfo();
    }
}
