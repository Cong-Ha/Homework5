package librarySystem;

import java.util.Scanner;

/**
 * LibraryFeeApp - Main application class for the Library Late Fee Calculator
 * Handles user interaction and displays late fee results
 */
public class LibraryFeeApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LateFeeCalculator calculator = new LateFeeCalculator();

        System.out.println("=== Library Late Fee Calculator ===");
        System.out.println();

        // Get number of late days from user
        System.out.print("Enter number of late days: ");
        int lateDays = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        // Get book type from user
        System.out.print("Enter book type (regular/premium): ");
        String bookType = scanner.nextLine().trim();

        // Calculate the late fee
        double fee = calculator.calculateFee(lateDays, bookType);

        // Display the result in a formatted manner
        if (fee == 0) {
            if (lateDays <= 0) {
                System.out.println("The book was returned on time. No late fee.");
            } else {
                System.out.println("Invalid input. No late fee assessed.");
            }
        } else {
            System.out.printf("The total late fee is $%.0f.%n", fee);
        }

        scanner.close();
    }
}
