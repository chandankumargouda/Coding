import java.util.Scanner;

public class ScannerDemo {

    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        // Read an integer
        System.out.print("Enter an integer: ");
        int intValue = scanner.nextInt();
        System.out.println("You entered integer: " + intValue);

        // Read a double
        System.out.print("Enter a double: ");
        double doubleValue = scanner.nextDouble();
        System.out.println("You entered double: " + doubleValue);

        // Read a boolean
        System.out.print("Enter a boolean (true/false): ");
        boolean booleanValue = scanner.nextBoolean();
        System.out.println("You entered boolean: " + booleanValue);

        // Consume the leftover newline character
        scanner.nextLine(); // This is important to clear the buffer after reading a boolean

        // Read a string (nextLine after nextBoolean to capture the remaining line)
        System.out.print("Enter a string: ");
        String stringValue = scanner.nextLine();
        System.out.println("You entered string: " + stringValue);

        // Close the scanner
        scanner.close();
    }
}
