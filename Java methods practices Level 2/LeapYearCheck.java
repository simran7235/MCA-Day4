import java.util.Scanner;

public class LeapYearCheck {

    // Method to check leap year
    public static boolean isLeapYear(int year) {
        if (year < 1582) {
            return false; // Not valid for years before Gregorian calendar
        }
        // Condition for leap year
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter a year (>=1582): ");
        int year = sc.nextInt();

        // Check validity
        if (year < 1582) {
            System.out.println("Year is not valid! Please enter a year >= 1582.");
        } else {
            // Call method and print result
            if (isLeapYear(year)) {
                System.out.println(year + " is a Leap Year.");
            } else {
                System.out.println(year + " is NOT a Leap Year.");
            }
        }
    }
}
