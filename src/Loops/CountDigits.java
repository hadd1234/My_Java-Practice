package Loops;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		int number = 0, count=0, originalnumber=0;
		System.out.print("Calculate digits. Enter number: ");
		number = keyboard.nextInt();
		originalnumber = number;
		if (number==0) {count=0;}
		else {number = Math.abs(number);}
		
		while (number!=0)
		{
			number = number/10;
			count++;
		}
		
		System.out.println("Entere number is: "+originalnumber+" And Digits are: "+count);
			
		keyboard.close();
	}

}
