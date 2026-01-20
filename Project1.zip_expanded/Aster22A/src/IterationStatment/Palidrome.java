package IterationStatment;

import java.util.Scanner;

public class Palidrome {

	public static void main(String[] args) {
		Scanner SC = new Scanner(System.in);
		System.out.println("Enter number=");
		int num = SC.nextInt();
		int copy = num;
		int rem = 0;
		int rev = 0;
		while (copy > 0) {

			rem = copy % 10;
			rev = rev * 10 + rem;
			copy = copy / 10;
		}
		if (num == rev) {
			System.out.println("Given number is palindrome=" + rev);

		} else {
			System.out.println("Given number is not palindrome=" + rev);
		}

	}

}
