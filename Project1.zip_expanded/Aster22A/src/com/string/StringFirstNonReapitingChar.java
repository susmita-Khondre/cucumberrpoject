package com.string;

public class StringFirstNonReapitingChar {

	static String s=new String("eelloomh");
	
	
	public static void main(String[] args) {
		
		for (int i = 0; i < s.length(); i++) {
			
				
			
			int count =1;
			
			while(i<s.length()-1 && s.charAt(i)==s.charAt(i+1) ) {
				
				count++;
				i++;
			}
			
			if(count>1) {
				
			}else {
				System.out.println("Non repeating charactor="+ s.charAt(i));	
				
			break;
		}
			
		}
		}
	}
	

