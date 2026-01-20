package com.StarPatterns;

import java.util.Iterator;

/*
    1
   1 2
  1 2 3
 1 2 3 4
line=Start=1 end =4
space=start=4 end=1
num =start=1 end=line

 */
public class StarPattern4 {
public static void main(String[] args) {
	for (int line = 1; line <=5; line++) {
		for (int space = 5; space>=line; space--) {
			System.out.print(" ");
			
		}
		for (int num = 1; num<=line; num++) {
			System.out.print(num+" ");
		}
		System.out.println(" ");
	}
}
}
