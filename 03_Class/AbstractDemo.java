// Demonstrating Abstract Classes
// Abstract classes act as a template. They cannot be instantiated themselves.
// They usually contain one or more abstract methods that force subclasses to provide an implementation.

abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    // Abstract method: Has no body. MUST be overridden by non-abstract subclasses.
    abstract void draw();

    // Concrete method: Has a complete implementation. Subclasses inherit this as-is.
    void description() {
        System.out.println("Shape Color: " + color);
    }
}

// A subclass of Shape
class Circle extends Shape {
    
    Circle(String color) {
        // Calls the constructor of the abstract class Shape
        super(color); 
    }

    // Providing the implementation for the inherited abstract method
    @Override
    void draw() {
        System.out.println("Drawing a Circle.");
    }
}

// Another subclass of Shape
class Rectangle extends Shape {
    
    Rectangle(String color) {
        super(color);
    }

    // Providing the implementation for the inherited abstract method
    @Override
    void draw() {
        System.out.println("Drawing a Rectangle.");
    }
}

public class AbstractDemo {
    public static void main(String[] args) {
        // Shape s = new Shape("Red"); // Compilation error: Cannot instantiate an abstract class
        
        // We can use an abstract class reference variable to point to a subclass object.
        Shape myCircle = new Circle("Red");
        myCircle.description(); // Uses concrete method from Abstract class
        myCircle.draw();        // Uses overridden method in Subclass
        
        System.out.println("--------------------");

        Shape myRectangle = new Rectangle("Blue");
        myRectangle.description();
        myRectangle.draw();
    }
}
