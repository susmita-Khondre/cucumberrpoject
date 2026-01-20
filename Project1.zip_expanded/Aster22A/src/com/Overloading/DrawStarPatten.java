
package com.Overloading;

import java.util.Iterator;

//import java.util.Iterator;

 public class DrawStarPatten{
	 
		 
		 public void DrawStarPatten1(int lines) {
			 for (int line = 1; line <= lines; line++) {
				
			
			  for (int space = 6; space >=line; space--) {
				  System.out.print(" ");
			  }
			  for (int ast = 1; ast<=line; ast++) {
				System.out.print("* ");
			}
			  System.out.println(" ");
				
			}
		 }
		 
	
		 public void DrawStarPatten1(int lines,boolean isnumbers) {
		 for (int line = 1; line <=lines; line++) {
			  for (int space = 6; space >=line; space--) {
				  System.out.print(" ");
			  }
			  for (int num = 1; num<=line; num++) {
				System.out.print(num+" ");
			}
			  System.out.println(" ");
				
			}
		 }
		 public static void main(String[] args) {
			
		
		 DrawStarPatten dp= new DrawStarPatten();
		 
		 dp.DrawStarPatten1(6);
		 dp.DrawStarPatten1(6, true);
		 } 	
	 }
 
		 
		 

	 
 