// Demonstrating Recursion in Java
// Recursion is the process where a method calls itself to solve a smaller piece of a problem.

class Factorial {
    // Recursive method to calculate factorial of a number
    int computeFact(int n) {
        // Base case: prevents infinite recursion. If n is 0 or 1, strictly return 1.
        if (n <= 1) {
            return 1;
        }
        
        // Recursive case: n * factorial of (n-1)
        // Since it calls itself, the call stack will build up until it hits the base case.
        return n * computeFact(n - 1);
    }
}

public class RecursionDemo {
    public static void main(String[] args) {
        Factorial f = new Factorial();
        
        System.out.println("Factorial of 3 is: " + f.computeFact(3)); // 3 * 2 * 1 = 6
        System.out.println("Factorial of 4 is: " + f.computeFact(4)); // 4 * 3 * 2 * 1 = 24
        System.out.println("Factorial of 5 is: " + f.computeFact(5)); // 5 * 4 * 3 * 2 * 1 = 120
    }
}
