package com.string;

import java.util.Scanner;

public class StringPalindrom {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Plese provide string here= ");
		String  Orginal=sc.next();
		
		String s=new String(Orginal);
	    String rev="";
	
	    for ( int i = s.length()-1 ; i>=0; i--) {
			rev=rev+s.charAt(i);
	    }
			if(s.equals(rev)) {
				System.out.println("Given string is Palindrom");
			
			}else {
			
			System.out.println("Given string is not Palindrom");
			}	
		
	}
	}


