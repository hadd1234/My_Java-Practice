package Loops;
//3.	Calculate the factorial of a number (e.g., 5! = 120)
public class Factorial {

	public static void main(String[] args) 
	{
		for (int i=1; i<=10; i++)
		{
			int f = 1;
			for (int j=1; j<=i; j++)
			{
				f *= j;
			}
			System.out.println("Factorial of "+i+" is "+f );
		}

	}

}
