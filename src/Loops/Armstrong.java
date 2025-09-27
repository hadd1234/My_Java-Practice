package Loops;

import java.util.Scanner;

public class Armstrong {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number to validate Armstrong: ");
        int number = keyboard.nextInt();
        int originalNumber = number;
        int armstrong = 0;

        // Count the number of digits
        int digits = String.valueOf(number).length();

        while (number > 0) {
            int digit = number % 10;
            armstrong += Math.pow(digit, digits); // digit raised to 'digits' power
            number /= 10;
        }

        if (armstrong == originalNumber) {
            System.out.println(originalNumber + " is an Armstrong number.");
        } else {
            System.out.println(originalNumber + " is NOT an Armstrong number.");
        }

        keyboard.close();
    }
}
