// Demonstrating Exception Handling Fundamentals, Uncaught Exceptions, and try/catch

public class ExceptionFundamentals {
    
    // Method to demonstrate an uncaught exception
    @SuppressWarnings("unused")
    static void generateUncaughtException() {
        System.out.println("Before uncaught exception.");
        int d = 0;
        // This will result in an ArithmeticException (divide by zero)
        // Since there is no try/catch, this exception will be "uncaught" and crash the thread.
        // Uncomment the line below to see the uncaught exception in action:
        int a = 10 / d; // Will throw exception here
        System.out.println("This is unreachable, a = " + a);
    }

    public static void main(String[] args) {
        System.out.println("Starting application...");
        
        // generateUncaughtException();
        
        // Using try and catch to handle the exception gracefully
        try {
            System.out.println("Inside try block. Attempting division by zero.");
            int a = 0;
            int b = 42 / a; // Throws an ArithmeticException
            System.out.println("This line will not be printed, b = " + b);
        } catch (ArithmeticException e) {
            // This block executes if an ArithmeticException occurs in the try block
            System.out.println("Catch block: Caught ArithmeticException - " + e.getMessage());
        }
        
        System.out.println("After catch block. Program continues to run gracefully.");
    }
}
