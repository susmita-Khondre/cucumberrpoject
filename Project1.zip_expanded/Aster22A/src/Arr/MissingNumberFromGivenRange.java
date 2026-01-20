package Arr;

import java.util.Scanner;

public class MissingNumberFromGivenRange {
	public static void main(String[] args) {

		Scanner SC = new Scanner(System.in);
		System.out.println(" Provide natural number = ");
		int num = SC.nextInt();

		int sum = 0;
		for (int i = 0; i <= num; i++) {
			sum = sum + i;
		}
		int add = 0;
		System.out.println("sum of Natural=" + sum);
		int[] x = new int[num];
		System.out.println("Enter numbers= ");
		for (int i = 0; i < x.length - 1; i++) {
			x[i] = SC.nextInt();

			add = add + x[i];

		}

		int MissingNum = 0;
		MissingNum = sum - add;
		System.out.println("Missing Number is= " + MissingNum);
	}

}
