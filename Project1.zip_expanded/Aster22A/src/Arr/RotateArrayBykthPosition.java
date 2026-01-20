package Arr;

import java.util.Scanner;

public class RotateArrayBykthPosition {

 
	public static void main(String[] args) {
		  Scanner SC=new Scanner(System.in);
		  System.out.println("Please provide Kth position= ");
		  int p =SC.nextInt();
		
		int [] x= {1,4,7,9,2,8,5,3};
		int temp=x.length-p;
				for (int i = x.length-p; i>=0; i--) {
			 
				
		System.out.print(x[i]);
		}
		for (int j =temp+1; j <x.length; j++) {
			System.out.print(x[j]);	
	
		
		}
	}
} 

