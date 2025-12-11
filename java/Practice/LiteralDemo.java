public class LiteralDemo {

    public static void main(String[] args) {
        // Integer literals
        int decimalInt = 42;              // Decimal (base 10)
        int octalInt = 052;               // Octal (base 8), starts with 0
        int hexInt = 0x2A;                // Hexadecimal (base 16), starts with 0x

        System.out.println("Integer Literals:");
        System.out.println("Decimal: " + decimalInt);
        System.out.println("Octal: " + octalInt);
        System.out.println("Hexadecimal: " + hexInt);

        // Floating-point literals
        float floatLiteral = 3.14f;       // Single-precision floating point, suffix 'f'
        double doubleLiteral = 3.14159;   // Double-precision floating point

        System.out.println("\nFloating-Point Literals:");
        System.out.println("Float: " + floatLiteral);
        System.out.println("Double: " + doubleLiteral);

        // Character literals
        char charLiteral = 'A';           // Single character
        char unicodeChar = '\u0041';      // Unicode representation of 'A'

        System.out.println("\nCharacter Literals:");
        System.out.println("Char: " + charLiteral);
        System.out.println("Unicode Char: " + unicodeChar);

        // String literals
        String stringLiteral = "Hello, World!"; // Sequence of characters

        System.out.println("\nString Literals:");
        System.out.println("String: " + stringLiteral);

        // Boolean literals
        boolean trueLiteral = true;      // Represents true
        boolean falseLiteral = false;    // Represents false

        System.out.println("\nBoolean Literals:");
        System.out.println("True: " + trueLiteral);
        System.out.println("False: " + falseLiteral);
    }
}
