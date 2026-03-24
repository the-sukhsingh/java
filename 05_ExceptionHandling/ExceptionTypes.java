// Demonstrating different Exception Types (Checked vs Unchecked) and multiple catch blocks

import java.io.FileReader;
import java.io.IOException;

public class ExceptionTypes {
    public static void main(String[] args) {
        System.out.println("--- Exception Types Demo ---");

        // 1. Unchecked Exceptions (RuntimeExceptions)
        // These do not need to be explicitly declared or caught, but they can be.
        try {
            int[] myNumbers = {1, 2, 3};
            System.out.println(myNumbers[10]); // Throws ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an unchecked exception: " + e);
        }

        System.out.println("\n----------------------------");

        // 2. Checked Exceptions
        // These MUST be handled (try-catch) or declared (throws) by the code.
        System.out.println("Attempting to read a file that doesn't exist...");
        try (FileReader fr = new FileReader("nonexistent_file.txt")) { // Throws FileNotFoundException (Try-with-resources)
            fr.read();
        } catch (IOException e) {
            System.out.println("Caught a checked exception: " + e);
        }
        
        System.out.println("\n----------------------------");

        // 3. Multiple catch blocks
        // Catch blocks must be ordered from most specific to most general exception type.
        try {
            int a = args.length;
            System.out.println("a = " + a);
            int b = 42 / a; 
            int[] c = { 1 };
            c[42] = 99;
            System.out.println("This won't print: b=" + b + ", c=" + c[0]);
        } catch (ArithmeticException e) {
            System.out.println("Divide by 0: " + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e);
        } catch (Exception e) { // General fallback
            System.out.println("Generic Exception caught: " + e);
        }
        
        System.out.println("End of program.");
    }
}
