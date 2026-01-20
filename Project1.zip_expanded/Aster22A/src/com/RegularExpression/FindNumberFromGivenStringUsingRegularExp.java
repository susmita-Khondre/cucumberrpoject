package com.RegularExpression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FindNumberFromGivenStringUsingRegularExp {
public static void main(String[] args) {
	
int Sum=0;
	String s="He11o Uma2";
	Pattern P=Pattern.compile("\\d");
	Matcher M=P.matcher(s);
	
	while(M.find()) {
		
		Sum=Sum+Integer.parseInt( M.group());
	
		
	}
	System.out.print(Sum);

}
}