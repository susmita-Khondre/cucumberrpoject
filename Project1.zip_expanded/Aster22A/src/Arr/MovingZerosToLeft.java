package Arr;

import java.util.Iterator;

public class MovingZerosToLeft {
	public static void main(String[] args) {
		int[] x = { 1, 4, 0, 3, 0, 2, 0, 3, 0 };
		System.out.println();
		for (int i = 0; i < x.length; i++) {

			for (int j = i + 1; j <= x.length; j++) {
				if (x[j] == 0) {

					int temp = x[j];
					x[j] = x[i];
					x[i] = temp;
				}
			}
			System.out.println(x[i]);
		}

	}
}
