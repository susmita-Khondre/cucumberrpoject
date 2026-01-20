package Arr;

import java.util.Arrays;

public class MaxProductOfTwoIntgerInArray {
	public static void main(String[] args) {

		int[] x = { 1, 4, 6, 2, 9 };
		Arrays.sort(x);
		for (int i = 0; i < x.length; i++) {
			System.out.print(x[i]);

		}
		System.out.println();
		int temp = (x[3] * x[4]);

		System.out.println("product=" + temp);
	}
}
