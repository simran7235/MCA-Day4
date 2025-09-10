import java.util.Arrays;

public class NumberCheckers {

    // Method to count digits
    public static int countDigits(int number) {
        return String.valueOf(Math.abs(number)).length();
    }

    // Method to extract digits into array
    public static int[] getDigits(int number) {
        String numStr = String.valueOf(Math.abs(number));
        int[] digits = new int[numStr.length()];
        for (int i = 0; i < numStr.length(); i++) {
            digits[i] = Character.getNumericValue(numStr.charAt(i));
        }
        return digits;
    }

    // Method to find sum of digits
    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += d;
        }
        return sum;
    }

    // Method to find sum of squares of digits
    public static int sumOfSquares(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, 2);
        }
        return sum;
    }

    // Method to check if Harshad Number
    public static boolean isHarshad(int number, int[] digits) {
        int sum = sumOfDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    // Method to find frequency of each digit (0–9)
    public static int[][] digitFrequency(int[] digits) {
        int[] freq = new int[10]; // to count each digit
        for (int d : digits) {
            freq[d]++;
        }

        // Store only digits that appear in a 2D array
        int count = 0;
        for (int f : freq) {
            if (f > 0)
                count++;
        }

        int[][] result = new int[count][2];
        int index = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                result[index][0] = i; // digit
                result[index][1] = freq[i]; // frequency
                index++;
            }
        }
        return result;
    }

    // Main method for testing
    public static void main(String[] args) {
        int number = 378; // Example number
        System.out.println("Number: " + number);

        // Count digits
        int count = countDigits(number);
        System.out.println("Count of digits: " + count);

        // Extract digits
        int[] digits = getDigits(number);
        System.out.println("Digits: " + Arrays.toString(digits));

        // Sum of digits
        int sum = sumOfDigits(digits);
        System.out.println("Sum of digits: " + sum);

        // Sum of squares of digits
        int sumSquares = sumOfSquares(digits);
        System.out.println("Sum of squares of digits: " + sumSquares);

        // Harshad check
        System.out.println("Is Harshad Number? " + isHarshad(number, digits));

        // Digit frequencies
        int[][] freq = digitFrequency(digits);
        System.out.println("Digit Frequencies:");
        for (int[] row : freq) {
            System.out.println("Digit " + row[0] + " -> " + row[1] + " times");
        }
    }
}
