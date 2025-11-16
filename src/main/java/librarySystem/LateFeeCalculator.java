package librarySystem;

/**
 * LateFeeCalculator - Utility class for calculating library late fees
 * Version 2: Different rates for regular ($2/day) and premium ($5/day) books
 */
public class LateFeeCalculator {

    // Constants for different book type rates
    private static final double REGULAR_RATE_PER_DAY = 2.0;
    private static final double PREMIUM_RATE_PER_DAY = 5.0;

    /**
     * Calculates the late fee based on the number of days a book is overdue and the book type
     *
     * @param lateDays the number of days the book is late
     * @param bookType the type of book ("regular" or "premium")
     * @return the total late fee amount in dollars
     */
    public double calculateFee(int lateDays, String bookType) {
        // Handle invalid input (negative days)
        if (lateDays < 0) {
            return 0.0;
        }

        // Return 0 if book is returned on time or early
        if (lateDays == 0) {
            return 0.0;
        }

        // Determine the rate based on book type
        // Treat invalid or unknown book types as regular by default
        double ratePerDay;
        if (bookType != null && bookType.equalsIgnoreCase("premium")) {
            ratePerDay = PREMIUM_RATE_PER_DAY;
        } else {
            // Default to regular rate for null, "regular", or any unknown type
            ratePerDay = REGULAR_RATE_PER_DAY;
        }

        // Calculate fee: number of late days * rate per day
        return lateDays * ratePerDay;
    }
}
