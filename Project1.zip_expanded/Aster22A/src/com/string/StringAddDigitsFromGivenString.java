package com.string;

public class StringAddDigitsFromGivenString {
	
	    public static void main(String[] args) {
	        String S1 = "a1b2c33d5";
	        int sum = 0;

	        for (int i = 0; i < S1.length(); i++) {
	            char ch = S1.charAt(i);
	            if (Character.isDigit(ch) ){
	                sum =sum+ Character.getNumericValue(ch);
	            }
	        }

	        System.out.println("The sum of digits in the string is: " + sum);
	    }
	}


