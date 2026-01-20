package com.string;

import java.util.Scanner;

public class StringDuplicateChar {

	

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Please provide String here= ");
		String s=sc.next();
	
		for (int i = 0; i < args.length; i++) {
			
		}
		for (int i = 0; i < s.length(); i++) {
			
			for (int j =i+1; j < s.length(); j++) {
				
				if(s.charAt(i)==s.charAt(j)) {
			
					System.out.println("Duplicate charactor="+ s.charAt(i));
					
				}
			
			
			}
			
		}
		
		
	}
}
