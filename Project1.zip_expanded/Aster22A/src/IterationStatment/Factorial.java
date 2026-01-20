package IterationStatment;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter you number= ");
		int num = sc.nextInt();
		int fact = 1;
		while (num > 0) {
			if (num > 0) {
				System.out.print(num);
			}
			if (num > 0) {
				System.out.print("*");
			}
			fact = fact * num;
			num = num - 1;

		}
		System.out.println("=" + fact);
	}
}
