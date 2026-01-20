package com.StarPatterns;

import java.util.Iterator;

/*
*
**
***
****
*****
******
*******
********
*********


line=Start=1 end =10
space=start=0 end=line
ast =start=1 end=line
 */
public class StarPattern2 {
	public static void main(String[] args) {

		for (int line = 1; line <= 10; line++) {
			if (line % 2 != 0) {
				for (int num = 1; num <= line; num++) {
					System.out.print(num);
				}
				System.out.println();
			} else  {
				char ch = 'a';
			
			for (int i = 1; i <= line; i++) {
			
				System.out.print(ch);
				ch++;
			}
			System.out.println();
		}
	}
	}
}

