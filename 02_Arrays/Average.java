
public class Average {

    public static void main(String args[]) {
        double nums[] = {10.1, 11.2, 12.3, 13.4, 14.5};
        double sum = 0;
        double avg;

        int i = 0;

        for (; i < nums.length;) {
            sum += nums[i];
            i++;
        }

        avg = sum / (double) nums.length;
        double result = 0.1 + 0.2;
        System.out.println(result); 
        System.out.println("The average of the given array is: " + avg);

    }
}


/*
0.30000000000000004
The average of the given array is: 12.299999999999999

Due to binary representation, some decimal values cannot be stored exactly:

----------------------------------------------------------------------------------------------
This happens because floating-point numbers in Java (and most programming languages) are stored in binary (base‑2) format using the IEEE 754 standard, and some decimal fractions cannot be represented exactly in binary.

Detailed Explanation
Binary Representation Limitation

Numbers like 0.1 and 0.2 cannot be represented exactly in binary floating-point.
In binary, 0.1 becomes an infinite repeating fraction (just like 1/3 is infinite in decimal: 0.3333...).
The closest representable binary values are stored instead.
What Actually Happens in Memory

0.1 is stored as approximately:

0.1000000000000000055511151231257827021181583404541015625
0.2 is stored as approximately:

0.200000000000000011102230246251565404236316680908203125
Adding them gives:

0.3000000000000000444089209850062616169452667236328125
When printed, Java shows the closest decimal representation:

0.30000000000000004
Why Java Prints the Extra Digits

System.out.println() converts the binary floating-point value back to decimal.
It prints enough digits to uniquely identify the stored value, so you see the tiny rounding error.
How to Avoid This
If you need exact decimal arithmetic (e.g., for money), use BigDecimal:


import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");
        BigDecimal sum = a.add(b);
        System.out.println(sum); // 0.3
    }
}
Or, if you just want to format the output:


public class Main {
    public static void main(String[] args) {
        double result = 0.1 + 0.2;
        System.out.printf("%.1f%n", result); // 0.3
    }
}
*/