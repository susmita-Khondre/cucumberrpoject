package com.StarPatterns;



/*
 * * * *
  * * *
   * *
    *
    *
   * *
  * * *
 * * * *

line=Start=1 end =5
space=start=1 end=5
ast =start=5 end=1

*/
public class StartPattern6 {

	public static void main(String[] args) {
		for (int line = 1; line <= 5; line++) {
			for (int space = 1; space<=line; space++) {
				System.out.print(" ");

			}
			for (int ast = 5; ast>=line; ast--) {
				System.out.print(" *");
			}
			System.out.println(" ");
		}
		for (int line = 1; line <= 5; line++) {
			for (int space = 5; space>=line; space--) {
				System.out.print(" ");

			}
			for (int ast = 1; ast<= line; ast++) {
				System.out.print(" *");
			}
			System.out.println(" ");
		}
	}

}
