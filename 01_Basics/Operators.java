
public class Operators {

    public static void main(String[] args) {
        System.out.println("Arithmetic Operators");
        int a = 10, b = 3;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b (integer) = " + (a / b));
        System.out.println("a / b (double) = " + (a / (double) b));
        System.out.println("a % b = " + (a % b));

        System.out.println("\nUnary Operators");
        int x = 5;
        System.out.println("x = " + x);
        System.out.println("x++ (post-increment) = " + (x++));
        System.out.println("after x++ x = " + x);
        x = 5;
        System.out.println("++x (pre-increment) = " + (++x));
        System.out.println("-x = " + (-x));
        System.out.println("~1 (bitwise complement) = " + (~1));

        System.out.println("\nAssignment & Compound Assignment");
        int c = 4;
        System.out.println("c = " + c);
        c += 5; // c = c + 5
        System.out.println("c += 5 -> " + c);
        c -= 2; // c = c - 2
        System.out.println("c -= 2 -> " + c);
        c *= 3; // c = c * 3
        System.out.println("c *= 3 -> " + c);
        c /= 2; // c = c / 2
        System.out.println("c /= 2 -> " + c);
        c %= 3; // c = c % 3
        System.out.println("c %= 3 -> " + c);
        int d = 8;
        d <<= 2; // left shift + assign
        System.out.println("d <<= 2 -> " + d);
        d >>= 1; // right shift + assign
        System.out.println("d >>= 1 -> " + d);

        System.out.println("\nRelational Operators");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        System.out.println("\nLogical Operators");
        boolean p = true, q = false;
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p && q = " + (p && q));
        System.out.println("p || q = " + (p || q));
        System.out.println("!p = " + (!p));
        // difference between & and && for booleans
        System.out.println("p & q = " + (p & q) + " (boolean AND, no short-circuit)");

        System.out.println("\nBitwise Operators (on ints)");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));

        System.out.println("\nShift Operators");
        int sh = 16;
        System.out.println("sh = " + sh);
        System.out.println("sh << 2 = " + (sh << 2));
        System.out.println("sh >> 2 = " + (sh >> 2));
        System.out.println("sh >>> 2 = " + (sh >>> 2));

        System.out.println("\nTernary Operator");
        System.out.println("max(a,b) = " + (a > b ? a : b));

        System.out.println("\nInstanceof Operator");
        String s = "hello";
        System.out.println("\"hello\" instanceof String = " + (s instanceof String));

        System.out.println("\nType Cast Operator");
        double dd = 9.78;
        int ii = (int) dd;
        System.out.println("dd = " + dd + ", (int)dd = " + ii);

        System.out.println("\nString Concatenation");
        System.out.println("" + "Hello" + " " + "World" + "!" );


    }
}


/*
Arithmetic Operators
a = 10, b = 3
a + b = 13
a - b = 7
a * b = 30
a / b (integer) = 3
a / b (double) = 3.3333333333333335
a % b = 1

Unary Operators
x = 5
x++ (post-increment) = 5
after x++ x = 6
++x (pre-increment) = 6
-x = -6
~1 (bitwise complement) = -2

Assignment & Compound Assignment
c = 4
c += 5 -> 9
c -= 2 -> 7
c *= 3 -> 21
c /= 2 -> 10
c %= 3 -> 1
d <<= 2 -> 32
d >>= 1 -> 16

Relational Operators
a > b: true
a < b: false
a >= b: true
a <= b: false
a == b: false
a != b: true

Logical Operators
p = true, q = false
p && q = false
p || q = true
!p = false
p & q = false (boolean AND, no short-circuit)

Bitwise Operators (on ints)
a & b = 2
a | b = 11
a ^ b = 9

Shift Operators
sh = 16
sh << 2 = 64
sh >> 2 = 4
sh >>> 2 = 4

Ternary Operator
max(a,b) = 10

Instanceof Operator
"hello" instanceof String = true

Type Cast Operator
dd = 9.78, (int)dd = 9

String Concatenation
Hello World!
*/