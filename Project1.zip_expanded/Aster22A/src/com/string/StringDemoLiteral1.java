package com.string;

public class StringDemoLiteral1 {

	static String s=new String("Hello");//String using new keyword always stored in Heap memory
	static String t="Hello";// String using literals are always stored in SCP
	public static void main(String[] args) {
		
	
	if(s==t) {
		System.out.println("Same Same");
	
	}	else {
		
		System.out.println("Different");
	}
	
	
	}
}
