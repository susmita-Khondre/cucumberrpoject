package com.string;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
	public static void main(String[] args) {
		Scanner SC = new Scanner(System.in);
		System.out.println("Enter String 1= ");
		String S1 = SC.nextLine();
		System.out.println("Enter String 2= ");

		String S2 = SC.nextLine();

		if (S1.length() == S2.length()) {
			System.out.println("Length is same");

		}
		char[] Array1 = S1.toCharArray();
		char[] Array2 = S2.toCharArray();

		Arrays.sort(Array1);
		Arrays.sort(Array2);

		if (Arrays.equals(Array1, Array2)) {

			System.out.println("String is Anagram");

		} else {
			System.out.println("String is not Anagram");

		}
	}
}
