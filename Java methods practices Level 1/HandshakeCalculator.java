import java.util.Scanner;

public class HandshakeCalculator {

    // Method to calculate maximum handshakes
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input from the user
        System.out.print("Enter the number of students: ");
        int students = scanner.nextInt();

        // Calculating handshakes
        int handshakes = calculateHandshakes(students);

        // Displaying the result
        System.out.println("The maximum number of handshakes among " + students + " students is " + handshakes);

        scanner.close();
    }
}
