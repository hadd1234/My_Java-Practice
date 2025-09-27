package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.lang3.ObjectUtils.Null;

public class HashSetDemo 
{
	public static void main(String[] args) 
	{
		// ways of declaring object
		HashSet mySet=new HashSet();
	//	Set myset=new HashSet();
	//	HashSet<String> mySet1= new HashSet<String>();
		
		//allow hetrogious data
		mySet.add(100);
		mySet.add(1.5);
		mySet.add(null);
		mySet.add(100);
		mySet.add("Welcome");
		mySet.add(100);
		mySet.add(null);
		
		// no order maintain and duplicate values not printed
		System.out.println(mySet);
		
		//size of set
		System.out.println("Size of set is: "+mySet.size());
		
		//rmoving by value not by index
		mySet.remove(1.5);
		System.out.println(mySet);
		
		//Insetion is not possible in HasMap
		//Access specific element not possible
		
		//There is work around 
		ArrayList al = new ArrayList(mySet);
		System.out.println("Value at 2nd posiotn is: "+al.get(2));
		
		//Read all values from Set using for..each loop
		for(Object x:mySet)
		{
			System.out.println(x);
			
		}
		
		//using iterator also we can acces the values
		Iterator<Object> it=mySet.iterator();
		while (it.hasNext()) 
		{
			System.out.println("Value is: "+it.next());
		}
		
		//clear hasset
		mySet.clear();
		System.out.println("Is set empty: "+mySet.isEmpty());
		
	}

}
