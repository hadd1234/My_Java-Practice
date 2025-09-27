package Loops;
//Print the multiplication table of a number (e.g., 7 x 1 to 7 x 10)
public class Multiplication {

	public static void main(String[] args) {
		for (int i=1; i<=10; i++)
		{
			for (int j=1; j<=10; j++)
			{
				System.out.println(i+" X "+j+" = "+i*j);
			}
		}

	}

}
