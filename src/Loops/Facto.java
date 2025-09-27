package Loops;

import java.util.Scanner;

public class Facto {

	public static void main(String[] args) {
		int number =0;
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Lets calculate factoral of number. Enter Number: ");
		number = keyboard.nextInt();
		int i =1, f=1;
		do
		{
			f *= i;
			i++;		
		}while(i<=number);
		System.out.println("Factoral of "+number+" is "+f);
		keyboard.close();
	}

}
