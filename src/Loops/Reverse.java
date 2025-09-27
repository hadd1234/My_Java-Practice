package Loops;
import java.awt.KeyboardFocusManager;
import java.util.Scanner;
public class Reverse 
{
	public static void main (String arg[])
	{
		Scanner keybord = new Scanner(System.in);
		System.out.print("Reverse number app. Enter Number: ");
		int number = keybord.nextInt();
		int reversed = 0;
		for(;number!=0;number=number/10)
		{
			int digit = number%10;
			reversed = reversed*10+digit;
		}
		System.out.println("Reverse number is: "+reversed);
		
		
	}

}
