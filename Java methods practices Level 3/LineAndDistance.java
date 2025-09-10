import java.util.Scanner;

public class LineAndDistance {

    // Method to compute Euclidean distance
    public static double findDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }

    // Method to find slope and intercept of line
    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        double[] result = new double[2];
        if (x1 == x2) {
            throw new ArithmeticException("Vertical line - slope is undefined!");
        }
        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;
        result[0] = slope;
        result[1] = intercept;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input points
        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();
        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        // Calculate distance
        double distance = findDistance(x1, y1, x2, y2);
        System.out.println("Euclidean Distance: " + distance);

        // Calculate line equation
        try {
            double[] line = findLineEquation(x1, y1, x2, y2);
            System.out.println("Equation of line: y = " + line[0] + "x + " + line[1]);
        } catch (ArithmeticException e) {
            System.out.println("Equation of line: x = " + x1 + " (Vertical line)");
        }
    }
}
