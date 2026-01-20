package com.string;

public class LastStringReverse {
	
	public static void main(String []args) {
		String s=new String("Hello Testing Shastra");
		String [] words=s.split(" ");
		String s1="";
		String s2="";
		
		s1=words[2];
		for(int i=s1.length()-1;i>0;i--) {
			s2=s2+s1.charAt(i);
			
			s=words[0]+" "+words[1]+" "+s2;
			
			
			
		}
		System.out.println(s);
		
		
	}
}
