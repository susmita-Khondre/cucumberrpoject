package com.string;

import java.util.Arrays;

public class StringAnagram {
public static void main(String[] args) {
	

	String S1="listen";
	String S2="sileny";

	if(S1.length()==S2.length()) {
		
		char []Array1=S1.toCharArray();
		char []Array2=S2.toCharArray();
		
	Arrays.sort(Array1);
	Arrays.sort(Array2);
		System.out.println(Array1);
		System.out.println(Array2);
	
	
		if(Arrays.equals(Array1, Array2)) {
			System.out.println("String is anagram");
		
	}else {
		System.out.println("String is not anagram");
	}
	
	}
}
}




