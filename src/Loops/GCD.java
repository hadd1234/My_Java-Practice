package Loops;

import java.util.Scanner;

public class GCD 
{
	public static void main(String args[])
	{
		int a=0, b=0;
		Scanner keyboard = new Scanner(System.in);
		System.out.print("To calculate GCD Enter first number: ");
		a= keyboard.nextInt();
		System.out.print("To calculate GCD Enter second number: ");
		b = keyboard.nextInt();
		if (a<=0 || b<=0) {System.out.println("Please enter positive number.");}
		else
		{
			while (a!=b) 
			{
				if(a>b) {a= a-b;}
				else {b=b-a;}
			}
			
		}
		System.out.println("GCD is: "+a);
		keyboard.close();
	}
}
