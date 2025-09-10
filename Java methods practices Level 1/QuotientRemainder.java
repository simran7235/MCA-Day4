import java.util.Scanner;

public class QuotientRemainder {

    // Method to find remainder and quotient
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor;
        int quotient = number / divisor;

        return new int[] { remainder, quotient };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.print("Enter the divisor: ");
        int divisor = sc.nextInt();

        // Prevent division by zero
        if (divisor == 0) {
            System.out.println("Error: Division by zero is not allowed!");
        } else {
            // Call method
            int[] result = findRemainderAndQuotient(number, divisor);

            // Print result
            System.out.println("Quotient: " + result[1]);
            System.out.println("Remainder: " + result[0]);
        }
    }
}
