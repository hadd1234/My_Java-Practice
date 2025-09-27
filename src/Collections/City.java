package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class City 
{
	public static void main(String[] args) 
	{
		Scanner keyboard = new Scanner(System.in);
		List<String> city = new ArrayList<>();
		for (int i=1; i<=5; i++)
		{
			System.out.print("Enter 5 Cities in the list. City no-"+i+" is: ");
			String cityname = keyboard.nextLine();
			city.add(cityname);
		}
		
		System.out.println("Below are the Cities");
		//city.forEach(C -> System.out.println(C));
		for(String C : city)
		{
			System.out.println("For each Loop "+C);
		}
		
		System.out.println("Add city at Index 2");
		city.add(2, "Banglore");
		city.forEach(C -> System.out.println(C));
		
		Iterator<String> Iterator = city.iterator();
		while (Iterator.hasNext())
		{
			String c = Iterator.next();
			if(c.equals("Banglore")) {
				Iterator.remove();
				System.out.println("Banglore city is removed");
			}		
		}
		System.out.println("Repalced Pune City");
		city.set(0, "Thane");
		
		System.out.println();
		System.out.println("Below is the final list of cities");
		city.forEach(C -> System.out.println(C));
		
		
		keyboard.close();
		
	}

}
