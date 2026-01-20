package com.string;

public class StringDemo{
public static void main(String[] args) {
	
	String s=new String("Hello Testing Shastra UMA");
	String[] words=s.split(" ");

	for(int i=0;i<words.length;i++) {
		
	
		StringBuffer sb=new StringBuffer(words[i]);
		sb.reverse();
		String temp=new String(sb);
		System.out.print(temp+ " ");
		
		
	}
	
	
	
}
	
	
}
