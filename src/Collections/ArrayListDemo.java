package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo 
{
	public static void main (String args[])
	{
		//Different ways of declaring arraylist
		ArrayList myArray = new ArrayList();
	//	List myListArray = new ArrayList();
	//	ArrayList<String> myList = new ArrayList<>();
		
		myArray.add(100);
		myArray.add(10.5);
		myArray.add("pune");
		myArray.add("mumbai");
		myArray.add(null);
		myArray.add(true);
		myArray.add(null);
		
		//size of arraylist is 7. starts from 1
		System.out.println("Size of MyAssry is: "+myArray.size());
	
		// Printling all items in array list
		System.out.println("Print array list: "+myArray);
		
		//Item remove at index 5. Index start form 0
		myArray.remove(5);
		System.out.println("Array list after item remove"+myArray);
		
		//insert item in array
		myArray.add(5, "java");
		System.out.println("Insert element in list: "+myArray);
		
		//modify value of particular index value
		myArray.set(2, "Slenium");
		System.out.println("Modified eelement "+myArray);
		
		//get paricular value
		myArray.get(5);
		System.out.println("Get eelement "+myArray.get(5));
		
		//reading using for loop
		for(int i=0; i<myArray.size(); i++)
		{
			System.out.println(myArray.get(i));
			
		}
		System.out.println();
		//reading data using for each loop. no index is used
		for(Object X:myArray)
		{
			System.out.println(X);
		}
		
		//Using Iterator class.No Index used in <> mention datatype.
		System.out.println();
		Iterator <Object> it=myArray.iterator();
		while (it.hasNext()) 
		{
			System.out.println(it.next());
		}
		
		// To check whether list is empty or not
		System.out.println("is list empty: "+myArray.isEmpty());
		
		//To remove mutiple elements you can use below method
		ArrayList<Object> myList2= new ArrayList();
		myList2.add("Slenium");
		myList2.add("mumbai");
		myArray.removeAll(myList2);
		System.out.println("After remove all "+myArray);
		
		//To clear all data from the list
		myArray.clear();
		System.out.println("is array list is empty "+myArray.isEmpty());
		
		
	}
}
