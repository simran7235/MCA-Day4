import java.util.Scanner;

public class TrigonometryCalculator {

    // Method to calculate sine, cosine, and tangent
    public static double[] calculateTrigonometricFunctions(double angle) {
        // Convert degrees to radians
        double radians = Math.toRadians(angle);

        // Calculate trig functions
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        // Return results in an array
        return new double[] { sine, cosine, tangent };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter angle in degrees: ");
        double angle = sc.nextDouble();

        // Call method
        double[] results = calculateTrigonometricFunctions(angle);

        // Print results
        System.out.printf("sin(%.2f°) = %.4f%n", angle, results[0]);
        System.out.printf("cos(%.2f°) = %.4f%n", angle, results[1]);
        System.out.printf("tan(%.2f°) = %.4f%n", angle, results[2]);
    }
}
