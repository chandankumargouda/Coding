public class DataTypeDemo {

    public static void main(String[] args) {
        // Primitive data types

        // 1. byte: 8-bit signed integer
        byte byteValue = 100;
        System.out.println("byte: " + byteValue);

        // 2. short: 16-bit signed integer
        short shortValue = 10000;
        System.out.println("short: " + shortValue);

        // 3. int: 32-bit signed integer
        int intValue = 100000;
        System.out.println("int: " + intValue);

        // 4. long: 64-bit signed integer
        long longValue = 10000000000L; // L at the end denotes a long literal
        System.out.println("long: " + longValue);

        // 5. float: 32-bit floating point
        float floatValue = 3.14f; // f at the end denotes a float literal
        System.out.println("float: " + floatValue);

        // 6. double: 64-bit floating point
        double doubleValue = 3.141592653589793;
        System.out.println("double: " + doubleValue);

        // 7. char: single 16-bit Unicode character
        char charValue = 'A';
        System.out.println("char: " + charValue);

        // 8. boolean: true or false
        boolean booleanValue = true;
        System.out.println("boolean: " + booleanValue);

        // Reference data type

        // String: a sequence of characters (reference type)
        String stringValue = "Hello, World!";
        System.out.println("String: " + stringValue);

        // Array (another example of a reference type)
        int[] intArray = {1, 2, 3, 4, 5};
        System.out.print("int array: ");
        for (int num : intArray) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
