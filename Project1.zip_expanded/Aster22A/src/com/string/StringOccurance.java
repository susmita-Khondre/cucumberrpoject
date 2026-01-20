package com.string;

public class StringOccurance {

	public static void main(String[] args) {
		
	
		
			
			String s=new String("Hello Testing Shatra");
			char [] ca= s.toCharArray();	
			for(int i=0;i<ca.length;i++) {
				System.out.println(ca[i]+"="+s.indexOf(ca[i],i));
		
			}
	}
}
		
		
