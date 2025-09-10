import java.util.Scanner;

public class TriangleRun {

    // Method to calculate number of rounds
    public static double calculateRounds(double side1, double side2, double side3) {
        // Perimeter of triangle
        double perimeter = side1 + side2 + side3;

        // Total distance to run = 5000 meters (5 km)
        double totalDistance = 5000;

        // Calculate rounds
        return totalDistance / perimeter;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take user input for 3 sides
        System.out.print("Enter side 1 of the triangular park (in meters): ");
        double side1 = sc.nextDouble();

        System.out.print("Enter side 2 of the triangular park (in meters): ");
        double side2 = sc.nextDouble();

        System.out.print("Enter side 3 of the triangular park (in meters): ");
        double side3 = sc.nextDouble();

        // Calculate number of rounds
        double rounds = calculateRounds(side1, side2, side3);

        System.out.println("The athlete needs to complete " + Math.ceil(rounds) + " rounds to cover 5 km.");
    }
}
