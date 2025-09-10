import java.util.Scanner;

public class SumNaturalNumbers {

    // Method to calculate sum of n natural numbers using loop
    public static int sumOfNaturalNumbers(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get input
        System.out.print("Enter a positive integer n: ");
        int n = sc.nextInt();

        // Check validity
        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            // Call method
            int result = sumOfNaturalNumbers(n);
            System.out.println("The sum of first " + n + " natural numbers is: " + result);
        }
    }
}
