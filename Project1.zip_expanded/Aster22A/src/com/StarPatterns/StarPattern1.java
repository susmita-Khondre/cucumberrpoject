package com.StarPatterns;

import java.util.Iterator;

/*
***********
*********
********
*******
******
*****
****
***
**
*
*
*/
public class StarPattern1 {

	public static void main(String[] args) {
		for (int line = 1; line <=10; line++) {
			for (int space =line-1; space <=line; space++) {
				System.out.print(" ");
			}	
			for (int ast = 10; ast>=line; ast--) {
				System.out.print("*");
				
			}
			System.out.println(" ");
		}
	}
}
