public class OperatorDemo {

    public static void main(String[] args) {
        // Variables for demonstration
        int a = 10, b = 5;
        boolean x = true, y = false;

        // Arithmetic Operators
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b)); // Addition
        System.out.println("a - b = " + (a - b)); // Subtraction
        System.out.println("a * b = " + (a * b)); // Multiplication
        System.out.println("a / b = " + (a / b)); // Division
        System.out.println("a % b = " + (a % b)); // Modulus

        // Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a == b: " + (a == b)); // Equal to
        System.out.println("a != b: " + (a != b)); // Not equal to
        System.out.println("a > b: " + (a > b));   // Greater than
        System.out.println("a < b: " + (a < b));   // Less than
        System.out.println("a >= b: " + (a >= b)); // Greater than or equal to
        System.out.println("a <= b: " + (a <= b)); // Less than or equal to

        // Logical Operators
        System.out.println("\nLogical Operators:");
        System.out.println("x && y: " + (x && y)); // Logical AND
        System.out.println("x || y: " + (x || y)); // Logical OR
        System.out.println("!x: " + !x);           // Logical NOT

        // Assignment Operators
        System.out.println("\nAssignment Operators:");
        int c = 10;
        c += 5; // c = c + 5
        System.out.println("c += 5: " + c);
        c -= 5; // c = c - 5
        System.out.println("c -= 5: " + c);
        c *= 2; // c = c * 2
        System.out.println("c *= 2: " + c);
        c /= 2; // c = c / 2
        System.out.println("c /= 2: " + c);
        c %= 3; // c = c % 3
        System.out.println("c %= 3: " + c);

        // Unary Operators
        System.out.println("\nUnary Operators:");
        int d = 5;
        System.out.println("++d: " + (++d)); // Pre-increment
        System.out.println("d++: " + (d++)); // Post-increment
        System.out.println("d after d++: " + d); // Showing the value after post-increment
        System.out.println("--d: " + (--d)); // Pre-decrement
        System.out.println("d--: " + (d--)); // Post-decrement
        System.out.println("d after d--: " + d); // Showing the value after post-decrement
        System.out.println("-d: " + (-d));     // Unary minus

        // Bitwise Operators
        System.out.println("\nBitwise Operators:");
        int p = 5; // Binary: 0101
        int q = 3; // Binary: 0011
        System.out.println("p & q: " + (p & q)); // Bitwise AND
        System.out.println("p | q: " + (p | q)); // Bitwise OR
        System.out.println("p ^ q: " + (p ^ q)); // Bitwise XOR
        System.out.println("~p: " + (~p));       // Bitwise NOT
        System.out.println("p << 1: " + (p << 1)); // Left shift
        System.out.println("p >> 1: " + (p >> 1)); // Right shift
        System.out.println("p >>> 1: " + (p >>> 1)); // Unsigned right shift

        // Ternary Operator
        System.out.println("\nTernary Operator:");
        int max = (a > b) ? a : b;
        System.out.println("The maximum of a and b is: " + max);

        // Instanceof Operator
        System.out.println("\nInstanceof Operator:");
        String str = "Hello, World!";
        boolean isString = str instanceof String;
        System.out.println("str instanceof String: " + isString);
    }
}
