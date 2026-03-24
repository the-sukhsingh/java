// Demonstrating Nested and Inner Classes
// A class defined within another class is called a nested class.

class OuterClass {
    // Private variable of the outer class
    private final int outerX = 100;

    // 1. Inner Class (Non-static nested class)
    // Inner classes have access to all members of their enclosing class, including private members!
    class InnerClass {
        void display() {
            System.out.println("InnerClass display method: outerX = " + outerX);
        }
    }

    void test() {
        // We can create an instance of the inner class within the outer class
        InnerClass inner = new InnerClass();
        inner.display();
    }
}

public class NestedInnerDemo {
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        // Calls a method on the outer object, which internally creates and uses the Inner object
        outer.test();
        
        // It is also possible to instantiate an inner class directly from outside,
        // but you MUST have an instance of the outer class first:
        OuterClass.InnerClass directInner = outer.new InnerClass();
        directInner.display();
    }
}
