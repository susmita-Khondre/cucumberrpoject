package com.SelDemo;

import org.testng.annotations.Test;

public class PrimeNumber {
	@Test
public static void primeNo() {



	
int num=1;
int counter=0;
while(num<=100) {
	for (int i = 1; i <=100; i++) {
		if(num%i==0) {
			counter++;
			
		}
		
	}if(counter>2) {
		System.out.println("Given number is prime number= "+ num);
	}
	num++;
}

}
}
