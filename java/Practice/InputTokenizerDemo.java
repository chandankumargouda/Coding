import java.util.StringTokenizer;
import java.util.Scanner;

public class InputTokenizerDemo {

    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.println("Enter different types of inputs (int double boolean string) separated by spaces:");

        // Read a line of input from the user
        String inputLine = scanner.nextLine();

        // Create a StringTokenizer to split the input line
        StringTokenizer tokenizer = new StringTokenizer(inputLine);

        // Extract and parse different types of data from the tokens
        try {
            // Parsing the input tokens
            int integerValue = Integer.parseInt(tokenizer.nextToken());
            double doubleValue = Double.parseDouble(tokenizer.nextToken());
            boolean booleanValue = Boolean.parseBoolean(tokenizer.nextToken());
            String stringValue = tokenizer.nextToken(); // Remaining token is the string

            // Print the extracted values
            System.out.println("Integer value: " + integerValue);
            System.out.println("Double value: " + doubleValue);
            System.out.println("Boolean value: " + booleanValue);
            System.out.println("String value: " + stringValue);
        } catch (Exception e) {
            System.out.println("Invalid input format. Please enter inputs in the format: int double boolean string");
        } finally {
            // Close the scanner
            scanner.close();
        }
    }
}
