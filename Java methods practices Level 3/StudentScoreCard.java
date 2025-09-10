import java.util.Random;
import java.util.Scanner;

public class StudentScoreCard {

    // Method to generate random PCM scores
    public static int[][] generateScores(int numStudents) {
        Random rand = new Random();
        int[][] scores = new int[numStudents][3]; // Physics, Chemistry, Maths

        for (int i = 0; i < numStudents; i++) {
            scores[i][0] = 10 + rand.nextInt(90); // Physics
            scores[i][1] = 10 + rand.nextInt(90); // Chemistry
            scores[i][2] = 10 + rand.nextInt(90); // Maths
        }
        return scores;
    }

    // Method to calculate total, average, and percentage
    public static double[][] calculateResults(int[][] scores) {
        int numStudents = scores.length;
        double[][] results = new double[numStudents][3];
        // [total, average, percentage]

        for (int i = 0; i < numStudents; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            // Rounding to 2 decimal places
            average = Math.round(average * 100.0) / 100.0;
            percentage = Math.round(percentage * 100.0) / 100.0;

            results[i][0] = total;
            results[i][1] = average;
            results[i][2] = percentage;
        }
        return results;
    }

    // Method to get Grade from percentage
    public static String getGrade(double percentage) {
        if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else if (percentage >= 40)
            return "E";
        else
            return "R";
    }

    // Method to display scorecard
    public static void displayScoreCard(int[][] scores, double[][] results) {
        System.out.println("ID\tPhysics\tChemistry\tMaths\tTotal\tAverage\t\tPercentage\tGrade");
        for (int i = 0; i < scores.length; i++) {
            int physics = scores[i][0];
            int chemistry = scores[i][1];
            int maths = scores[i][2];
            double total = results[i][0];
            double avg = results[i][1];
            double percent = results[i][2];
            String grade = getGrade(percent);

            System.out.printf("%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t\t%.2f%%\t\t%s%n",
                    (i + 1), physics, chemistry, maths, total, avg, percent, grade);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();

        // Step 1: Generate scores
        int[][] scores = generateScores(numStudents);

        // Step 2: Calculate results
        double[][] results = calculateResults(scores);

        // Step 3: Display scorecard
        displayScoreCard(scores, results);
    }
}
