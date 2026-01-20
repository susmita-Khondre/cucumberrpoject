package com.string;

public class StringNonRepeatingChar {

	static String s=new String("Helloomh");
	
	
	public static void main(String[] args) {
		
		for (int i = 0; i < s.length(); i++) {
			
				
			
			int count =1;
			
			while(i<s.length()-1 && s.charAt(i)==s.charAt(i+1) ) {
				
				count++;
				i++;
			}
			
			if(count>1) {
				System.out.println("repeating charactor="+ s.charAt(i));
			}else {
				//System.out.println("First Non repeating charactor="+ s.charAt(i));	
				
		
		}
			
		}
		}
	}
	

