import java.util.Random;

public class EmployeeBonusCalculator {

    // Method to generate random salary and years of service
    public static int[][] generateEmployeeData(int numEmployees) {
        Random rand = new Random();
        int[][] data = new int[numEmployees][2]; // [salary, years]

        for (int i = 0; i < numEmployees; i++) {
            int salary = 10000 + rand.nextInt(90000); // 5-digit salary
            int years = rand.nextInt(16); // years of service 0–15
            data[i][0] = salary;
            data[i][1] = years;
        }
        return data;
    }

    // Method to calculate bonus and new salary
    public static double[][] calculateBonusAndNewSalary(int[][] employeeData) {
        double[][] result = new double[employeeData.length][3];
        // [old salary, bonus, new salary]

        for (int i = 0; i < employeeData.length; i++) {
            int oldSalary = employeeData[i][0];
            int years = employeeData[i][1];

            double bonusPercentage = (years > 5) ? 0.05 : 0.02;
            double bonus = oldSalary * bonusPercentage;
            double newSalary = oldSalary + bonus;

            result[i][0] = oldSalary;
            result[i][1] = bonus;
            result[i][2] = newSalary;
        }
        return result;
    }

    // Method to calculate totals
    public static void calculateAndDisplayTotals(int[][] employeeData, double[][] salaryData) {
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        double totalBonus = 0;

        System.out.printf("%-5s %-10s %-10s %-10s %-10s %-10s%n",
                "ID", "Salary", "Years", "Bonus", "NewSalary", "Status");

        for (int i = 0; i < employeeData.length; i++) {
            int oldSalary = employeeData[i][0];
            int years = employeeData[i][1];
            double bonus = salaryData[i][1];
            double newSalary = salaryData[i][2];

            totalOldSalary += oldSalary;
            totalNewSalary += newSalary;
            totalBonus += bonus;

            String status = (years > 5) ? "5% Bonus" : "2% Bonus";

            System.out.printf("%-5d %-10d %-10d %-10.2f %-10.2f %-10s%n",
                    (i + 1), oldSalary, years, bonus, newSalary, status);
        }

        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-5s %-10.2f %-10s %-10.2f %-10.2f %-10s%n",
                "SUM", totalOldSalary, "", totalBonus, totalNewSalary, "");
    }

    public static void main(String[] args) {
        int numEmployees = 10;

        // Step 1: Generate employee data
        int[][] employeeData = generateEmployeeData(numEmployees);

        // Step 2: Calculate bonus and new salary
        double[][] salaryData = calculateBonusAndNewSalary(employeeData);

        // Step 3: Display table with totals
        calculateAndDisplayTotals(employeeData, salaryData);
    }
}
