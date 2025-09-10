import java.util.Scanner;

public class SumNaturalNumbersComparison {

    // Recursive method to find sum of first n natural numbers
    public static int recursiveSum(int n) {
        if (n == 1) {
            return 1;
        }
        return n + recursiveSum(n - 1);
    }

    // Formula method to find sum of first n natural numbers
    public static int formulaSum(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter a natural number n: ");
        int n = sc.nextInt();

        // Check if n is a natural number
        if (n <= 0) {
            System.out.println("Invalid input! Please enter a natural number (n > 0).");
            return;
        }

        // Calculate using recursion
        int sumRecursive = recursiveSum(n);

        // Calculate using formula
        int sumFormula = formulaSum(n);

        // Print results
        System.out.println("Sum using recursion: " + sumRecursive);
        System.out.println("Sum using formula: " + sumFormula);

        // Compare results
        if (sumRecursive == sumFormula) {
            System.out.println("✅ Both methods give the same result.");
        } else {
            System.out.println("❌ Results are different, check the code again.");
        }
    }
}
