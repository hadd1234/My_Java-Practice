package Loops;

import java.util.Scanner;

public class palindrome 
{
	public static void main (String args[])
	{
		int number = 0;
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Enter number. Check palindrome: ");
		number = keyboard.nextInt();
		String palindrome = String.valueOf(number);
		String rev = "";
		for(int i=palindrome.length()-1; i>=0; i--)
		{
			rev += palindrome.charAt(i);
		}
		
		int revnum = Integer.valueOf(rev);
		
		if (number==revnum)
		{
			System.out.println("Number is palindrome");
		}
		else
		{
			System.out.println("Number is not palindrome");
		}
		keyboard.close();
		
		
	}

}
