import java.time.Duration;
import java.util.Scanner;

public class ATM {
	static double balance = 10000.00;
	static String lastTrans = "";
	public static void main(String[] args) 
	{
		Scanner keyboard = new Scanner(System.in);
		int option = 0;
		do 
		{
			
			System.out.println("ATM Menu Options");
			System.out.println("1.	Check Balance");
			System.out.println("2.	Deposit Amount");
			System.out.println("3.	Withdraw Amount");
			System.out.println("4.	View Last Transaction");
			System.out.println("5.	Exit");
			System.out.print("Enter your option between 1-5: ");
			option = keyboard.nextInt();
			while (option<1||option>5)
			{
				System.out.print("Enter your option between 1-5: ");
				option = keyboard.nextInt();
			}
			switch (option) 
			{
				case 1: System.out.println("Balance is: "+fn_checkBalance());
						break;
						
				case 2: System.out.println("Enter deposit amount: ");
						double depositAmt = keyboard.nextDouble();
						fn_depositAmt(depositAmt);
						break;
				
				case 3: System.out.println("Enter withdrawal amount: ");
						double withdrawalAmt = keyboard.nextDouble();
						fn_withdrawalAmt(withdrawalAmt);
						break;
				
				case 4: System.out.println("Your Last Transaction is: "+fn_lastTransaction());
						break;
						
				default: System.out.println("Exiting System.");
				
			}
			
		}while(option!=5);
		keyboard.close();
		
	}
	public static String fn_checkBalance() 
	{
		return String.format("%.2f", balance);
	}
	public static void fn_depositAmt(double a) 
	{
		balance += a;
		lastTrans = a+" Amt Deposited";
		System.out.println(String.format("%.2f", a)+" :is deposited");
	}
	public static void fn_withdrawalAmt(double b)
	{
		if (balance > b)
		{
			balance -= b;
			lastTrans = b+" Amt Withdrawal";
			System.out.println(String.format("%.2f", b)+" :Amount Withdrawn");
		}
		else
		{
			System.out.println("Insufficient Balance");
		}
	}
	public static String fn_lastTransaction() 
	{
		return lastTrans;
	}

}
