package Arr;

import java.util.Scanner;

public class FindPairOfIntegers {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter Valid Number= ");
		int num=sc.nextInt();
		System.out.println("Enter Valid Number for Array= ");
	
		int []x=new int[num];
		for (int i = 0; i <x.length; i++) {
		
			x[i] = sc.nextInt();
			
		
		}
		for (int i = 0; i < x.length; i++) {
			for (int j = i+1; j < x.length; j++) {
				int sum=(x[i]+x[j]);
				
				if(sum==num) {
					
					System.out.println("Given numbers are pairs= "+x[i]+","+x[j]);
				}
				
			}
		}
		
	}	

}