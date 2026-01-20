package com.StarPatterns;
/*
1
12
123
1234

line=Start=1 end =10
space=start=0 end=line
ast =start=1 end=line
 */

public class StarPattern3 {
	public static void main(String[] args) {

		for (int line = 1; line <= 5; line++) {

			for (int space = 0; space >= line; space--) {
				System.out.print(" ");

			}
			for (int num = 1; num <= line; num++) {
				System.out.print(num);

			}
			System.out.println(" ");
		}
	}
}
