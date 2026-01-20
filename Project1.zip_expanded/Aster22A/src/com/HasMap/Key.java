package com.HasMap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class Key {

	public static void main(String[] args) {
		HashMap hm = new HashMap();
		hm.put(1, "A");
		hm.put(5, "B");
		hm.put(6, "C");
		hm.put(8, "D");
		hm.put(null, null);
		System.out.println("1st way Keys using for each");
		
		Set key = hm.keySet();
		for (Object Keys : key) {

			System.out.println(hm.get(Keys));
		
			
		}
		System.out.println("2nd way Keys using while");
		
			Set key1=hm.keySet();
			Iterator itr=key1.iterator();
			while(itr.hasNext()) {
				System.out.println(hm.get(itr.next()));
				
			}
			
			System.out.println("3rd way values using for each");
			Collection values=hm.values();
			for(Object value:values) {
				System.out.println(value);
			}
			
			
			System.out.println("4th way values using while");	
			
			Iterator itr1=values.iterator();
			while(itr1.hasNext()) {
				
				System.out.println(itr1.next());
			}
			
			
			
		}

	}

