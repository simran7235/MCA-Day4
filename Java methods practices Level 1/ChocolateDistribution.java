import java.util.Scanner;

public class ChocolateDistribution {

    // Method to find remainder and quotient
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor;
        int quotient = number / divisor;
        return new int[] { remainder, quotient };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter the number of chocolates: ");
        int numberOfChocolates = sc.nextInt();

        System.out.print("Enter the number of children: ");
        int numberOfChildren = sc.nextInt();

        // Prevent division by zero
        if (numberOfChildren == 0) {
            System.out.println("Error: Number of children cannot be zero!");
        } else {
            // Call method
            int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);

            // Print result
            System.out.println("Each child will get " + result[1] + " chocolates.");
            System.out.println("Remaining chocolates: " + result[0]);
        }
    }
}
