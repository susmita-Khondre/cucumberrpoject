package com.string;

import java.util.Iterator;

import javax.swing.text.StyledEditorKit.ForegroundAction;

public class MemoriseString {
public static void main(String[] args) {
	

	
	String S="He11o";
	int sum=0;
	for (int i = 0; i < S.length(); i++) {
		char ch=S.charAt(i);
		if(Character.isDigit(ch)) {
			sum=sum+Character.getNumericValue(ch);
			
		}
		
		
	}
	System.out.println(sum);	
}

	
}
