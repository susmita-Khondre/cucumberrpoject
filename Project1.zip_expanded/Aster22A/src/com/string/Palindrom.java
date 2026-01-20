package com.string;

import java.util.Scanner;


public class Palindrom {
	
public static void main(String[] args) {

	Scanner SC=new Scanner(System.in);
	System.out.println("enter string statment= ");
	String S1=SC.nextLine();
	
	String S2="";
	for (int i = S1.length()-1; i>=0; i--) {
		char ch=S1.charAt(i);
		S2=S2+ch;
		
	}
	if(S1.equals(S2)) {
		System.out.println("String is palindrome");
		
	}else
		System.out.println("Strng is not palindorme");
}
}
