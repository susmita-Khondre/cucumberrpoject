package com.string;

public class StringDemoLiteral {

	static String s= "Susmita";//String creation using literal //It is imutable stored SCP(String buffer pool)
	public static void main(String[] args) {
		String t=s.concat(" Pravin Khondre");
		System.out.println(s);
		System.out.println(t);
		
	}
	
}
