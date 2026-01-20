package Arr;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class AvgAndSumofNum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int s = sc.nextInt();

		int[] arr = new int[s];

		for (int i = 0; i < s; i++) {
			if (sc.hasNextInt()) {
				arr[i] = sc.nextInt();

			}

		}
		

		int sum = 0;
		int avg = 0;
		for (int i = 0; i < s; i++) {
			sum = sum + arr[i];
		}
		System.out.println("\nsum of elements= " + sum);
		avg = sum / arr.length;
		System.out.println("Average of elements= " + avg);

	}

}
