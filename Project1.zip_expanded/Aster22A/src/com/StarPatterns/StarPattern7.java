package com.StarPatterns;

/*
1
a b
1 2 3
a b c d



*/
public class StarPattern7 {
	public static void main(String[] args) {

		for (int line = 1; line <= 4; line++) {
			if (line % 2 != 0) {
				for (int num = 1; num <= line; num++) {
					System.out.print(num + " ");

				}
			} else {

				char ch = 'a';
				for (int alpha = 1; alpha <= line; alpha++) {

					System.out.print(ch + " ");
					ch++;
				}

			}
			System.out.println(" ");
		}

	}
}
