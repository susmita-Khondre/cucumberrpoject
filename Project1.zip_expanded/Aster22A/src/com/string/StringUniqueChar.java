package com.string;

public class StringUniqueChar {

	
	public static void main(String[] args) {
		String s=new String("Hello");
		
	for(int i=0;i<s.length();i++) {
		
		for(int j=i+1;j<s.length();j++) {
			 if(s.charAt(i)==s.charAt(j)  ) {
				 i++;
				 System.out.println(s.charAt(i));
				 break;
			 }else {
				 
				
				 break;
				 
			 }
			
		}
	}
	
		
	}

}