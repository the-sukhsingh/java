// Demonstrating Class Fundamentals, Declaring Objects, and Introducing Methods

// 1. Class Fundamentals
// A class is a template or blueprint for creating objects.
class Box {
    // Instance variables (state)
    double width;
    double height;
    double depth;

    // 2. Introducing Methods
    // A method defines the behavior of the class.
    
    // Method that calculates and returns a value
    double computeVolume() {
        return width * height * depth;
    }
    
    // Method that takes parameters to initialize instance variables
    void setDimensions(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }
}

public class Fundamentals {
    public static void main(String[] args) {
        // 3. Declaring Objects
        // 'new' keyword dynamically allocates memory for an object.
        Box myBox1 = new Box(); 
        Box myBox2 = new Box();

        // Calling a method with parameters to assign values to myBox1
        myBox1.setDimensions(10, 20, 15);
        
        // Directly assigning values to myBox2's instance variables
        myBox2.width = 3;
        myBox2.height = 6;
        myBox2.depth = 9;

        // Calling a method to get a computed value
        double vol1 = myBox1.computeVolume();
        System.out.println("Volume of myBox1 is " + vol1);
        System.out.println("Volume of myBox2 is " + myBox2.computeVolume());
    }
}
