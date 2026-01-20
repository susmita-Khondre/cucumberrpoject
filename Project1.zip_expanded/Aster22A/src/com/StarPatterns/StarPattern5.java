package com.StarPatterns;

import java.util.Iterator;

/*
    *
   * *
  * * *
 * * * *
  * * *
   * *
    *

line=Start=1 end =5
space=start=5 end=1
num =start=1 end=line

*/
public class StarPattern5 {

	public static void main(String[] args) {
		for (int line = 1; line < 5; line++) {
			for (int space = 5; space>=line; space--) {
				System.out.print(" ");
				
			}
			for (int ast = 1; ast <=line; ast++) {
				System.out.print("* ");
				
			}
			System.out.println(" ");
			
		}
		for (int line = 1; line <=5; line++) {
			for (int space = 1; space<=line; space++) {
				System.out.print(" ");
				
			}
			for (int ast = 5; ast>=line; ast--) {
				System.out.print("* ");
				
			}
			System.out.println(" ");
			
		}
	}
}
