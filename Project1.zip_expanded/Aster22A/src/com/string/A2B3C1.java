package com.string;

public class A2B3C1 {

	//input=a2b3c1
	//output=aabbbc
	public static void main(String [] args) {
		String s=new String("a4b3c2");
		
	for(int i=0;i<s.length();i++) {
		
		if(Character.isAlphabetic(s.charAt(i))){
			System.out.println(s.charAt(i));
		}else {
			 
				
			
			int x=Character.getNumericValue(s.charAt(i));
			for (int j = 1; j<x; j++) {
				System.out.println(s.charAt(i-1));
			
		}
		
	}
		
	}
}}
