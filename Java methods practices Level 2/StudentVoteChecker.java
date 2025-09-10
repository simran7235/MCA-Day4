import java.util.Scanner;

public class StudentVoteChecker {

    // Method to check if a student can vote
    public static boolean canStudentVote(int age) {
        if (age < 0) {
            return false; // Invalid negative age
        }
        return age >= 18; // Eligible if 18 or above
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array to store ages of 10 students
        int[] ages = new int[10];

        // Take input and check eligibility
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();

            if (canStudentVote(ages[i])) {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + ") can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + ") cannot vote.");
            }
        }
    }
}
