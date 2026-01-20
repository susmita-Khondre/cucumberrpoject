package com.FactorialOfNum;

public class Fact {

	
	public static void main(String[] args) {
		
		
		int fact=1;
		int num=5;
		
		while(num>=1) {
			
			fact=num*fact;
			num=num-1;
			
			
		}
		 System.out.println("Factorial of number"+"="+fact);
	}
}
