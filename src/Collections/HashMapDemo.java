package Collections;

import java.util.Map;
import java.util.Map.Entry;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo 
{
	public static void main(String[] args) 
	{
		//declarations ways
		//HashMap myMap=new HashMap();
		//Map myMap1 = new HashMap();
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		
		hm.put(101, "Scott");
		hm.put(102, "Jon");
		hm.put(103, "tt");
		hm.put(104, "bb");
		hm.put(102, "Scoot");
	
		
		//duplicate key not allowed but suplicate values are allowed
		//Order is not maintain
		System.out.println(hm);
		
		//Size of hasmap
		System.out.println("Size of hasmap is: "+hm.size());
		
		//remove pair. you can remove pair only. only key/value will not allow to remove
		hm.remove(101);
		System.out.println("After removing pair 101: "+hm);
		
		//Get value of particular key
		System.out.println("Value of 104 key is: "+hm.get(104));
		
		//Get only keys or only values or keys along wih values
		System.out.println("only keys: "+hm.keySet());
		System.out.println("Only values: "+hm.values());
		System.out.println("Key and values:  "+hm.entrySet());
		
		//Reading vlues from hashmap
		//For each loop
		for(int k :hm.keySet())
		{
			System.out.println(k+"           "+hm.get(k));
		}
		
		//Iterator
		Iterator<Entry<Integer, String>> it=hm.entrySet().iterator();
		
		while (it.hasNext()) 
		{
			Entry<Integer, String> entry =it.next();
			System.out.println(entry.getKey()+"       "+entry.getValue());
			
		}
		
		//clear all values and isempty
		hm.clear();
		System.out.println("is list empty: "+hm.isEmpty());
	}

}
