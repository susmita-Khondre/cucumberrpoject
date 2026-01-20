package com.ControlStatment;

import java.util.Scanner;

public class ControlStatment {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Please Enter Valid Age: ");
	int age=sc.nextInt();
	
	
	if(age>0 && age<=120) {
		if(age<6) {
			System.out.println("Enjoy your childhood!");
		}
		else if(age>6 && age<=18) {
			System.out.println("Go to the School");
			
		}
		else if(age>18 && age<=35) {
			System.out.println("You are adult");
			
		}
		
		else if(age>35 && age<=60) {
			System.out.println("you are middle adult");
			
		}
		else if(age>60 && age<=120) {
			System.out.println("you are Sinor citizen");
			
		}
		
		
		
	}
	else
		System.out.println("Please Enter Valid Age");
			

}
	
}
