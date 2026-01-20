package Arr;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MovingZerosToRight {
	public static void main(String[] args) {
		int x[] = { 2, 0, 6, 8, 0, 5, 0, 0 };
		for (int i = 0; i < x.length; i++) {
			for (int j = i + 1; j < x.length; j++) {
				if (x[i] == 0) {
					int temp = x[i];
					x[i] = x[j];
					x[j] = temp;
				}
			}
			System.out.print(x[i]);
		}
	}
}
