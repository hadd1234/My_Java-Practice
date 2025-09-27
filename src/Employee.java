import java.util.Scanner;

public class Employee {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // Input
        System.out.print("Enter Employee Name: ");
        String employeeName = keyboard.nextLine();

        System.out.print("Enter Employee ID: ");
        int employeeId = keyboard.nextInt();

        System.out.print("Enter Performance Rating (1 to 5): ");
        int performanceRating = keyboard.nextInt();

        while (performanceRating < 1 || performanceRating > 5) {
            System.out.print("Invalid rating. Enter Performance Rating (1 to 5): ");
            performanceRating = keyboard.nextInt();
        }

        System.out.print("Enter Monthly Salary: ");
        double monthlySalary = keyboard.nextDouble();

        // Processing
        double annualSalary = calculateAnnualSalary(monthlySalary);
        double bonus = calculateBonus(annualSalary, performanceRating);
        double totalIncome = annualSalary + bonus;
        double tax = calculateTax(totalIncome);
        double takeHome = totalIncome - tax;

        // Output
        System.out.println("\n**** Final Output ****");
        System.out.println("Employee Name: " + employeeName + " | ID: " + employeeId);
        System.out.println("Annual Salary: ₹" + annualSalary);
        System.out.println("Bonus Amount: ₹" + bonus);
        System.out.println("Total Income: ₹" + totalIncome);
        System.out.println("Tax Deducted: ₹" + tax);
        System.out.println("Final Take-home Income: ₹" + takeHome);

        keyboard.close();
    }

    public static double calculateAnnualSalary(double monthlySalary) {
        return monthlySalary * 12;
    }

    public static double calculateBonus(double annualSalary, int rating) {
        switch (rating) {
            case 5: return annualSalary * 0.20;
            case 4: return annualSalary * 0.15;
            case 3: return annualSalary * 0.10;
            case 2: return annualSalary * 0.05;
            default: return 0;
        }
    }

    public static double calculateTax(double income) {
        if (income > 1500000) {
            return income * 0.30;
        } else if (income >= 1000001 && income <= 1500000) {
            return income * 0.20;
        } else if (income >= 500001 && income <= 1000000) {
            return income * 0.10;
        } else {
            return 0;
        }
    }
}
