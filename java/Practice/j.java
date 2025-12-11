import java.util.Scanner;

public class j {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for the number of subjects
        System.out.print("Enter the number of subjects: ");
        int numberOfSubjects = scanner.nextInt();

        // Create an array to store the marks
        int[] marks = new int[numberOfSubjects];

        // Read the marks from the keyboard
        System.out.println("Enter the marks for " + numberOfSubjects + " subjects:");
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.print("Mark for subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
        }

        // Calculate total marks
        int totalMarks = 0;
        for (int mark : marks) {
            totalMarks += mark;
        }

        // Calculate percentage
        double percentage = (double) totalMarks / numberOfSubjects;

        // Display the results
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");

        // Close the scanner
        scanner.close();
    }
}
