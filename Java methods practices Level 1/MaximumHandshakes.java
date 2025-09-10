import java.util.Scanner;

public class MaximumHandshakes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter the number of students: ");
        int numberOfStudents = scanner.nextInt();

        // Calculate maximum number of handshakes
        int numberOfHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Display the result
        System.out.println("The maximum number of handshakes is: " + numberOfHandshakes);

        scanner.close();
    }
}
