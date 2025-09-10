import java.util.Scanner;

public class SpringSeason {

    // Method to check if the date is in Spring Season
    public static boolean isSpringSeason(int month, int day) {
        // Spring: March 20 (3/20) → June 20 (6/20)

        if ((month == 3 && day >= 20 && day <= 31) || // March 20 - March 31
                (month == 4 && day >= 1 && day <= 30) || // April (whole month)
                (month == 5 && day >= 1 && day <= 31) || // May (whole month)
                (month == 6 && day >= 1 && day <= 20)) { // June 1 - June 20
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        // Check and print result
        if (isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
