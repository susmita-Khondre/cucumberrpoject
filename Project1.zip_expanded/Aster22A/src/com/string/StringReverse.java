package com.string;

public class StringReverse {

	public static void main(String[] args) {
		
		String s=new String("Hello");
		String words[]=s.split(" ");
	for(int i=0;i<=words.length-1 ;i++) {
			
		String temp=words[i];//*
		
		for(int j=temp.length()-1;j>=0;j--) {
			
			System.out.print(temp.charAt(j));
		}
		
		System.out.print(" ");
		}
	
	}
	
}
