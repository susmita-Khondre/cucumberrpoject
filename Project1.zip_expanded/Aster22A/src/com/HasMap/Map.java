package com.HasMap;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class Map {

	
	public static void main(String[] args) {
		HashMap hm=new HashMap();
		hm.put(1, "A");
		hm.put(5, "B");
		hm.put(6, "C");
		hm.put(8, "D");
		hm.put(null, null);
		
		
			Set entries=hm.entrySet();
			 Iterator<Entry> itr =entries.iterator();
			while(itr.hasNext()) {
			Entry e	=itr.next();
		
				 System.out.println(e.getKey()+"\t"+e.getValue());
			}
			
		}
	}

 