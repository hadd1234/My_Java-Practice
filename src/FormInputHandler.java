import java.util.Scanner;

public class FormInputHandler {

	public static void main(String[] args) 
	{
		Scanner keyboard = new Scanner(System.in);
		try
		{
			String name ="";
			System.out.print("Please enter name.");
			name = keyboard.nextLine();
			validatename(name);
			System.out.println("You have entered: "+name);
		}catch (IllegalArgumentException e)
		{
			System.out.println(e.getMessage());
		}finally 
		{
			keyboard.close();
		}
		
	}

	private static void validatename(String name) throws IllegalArgumentException 
	{
		if (name == null || name.trim().isEmpty())
		{
			//System.out.println("Error: name is empty.");
			throw new IllegalArgumentException("Error: name is empty.");
		}	
		
	}

}
