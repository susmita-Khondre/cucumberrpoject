package com.Recursion;

public class HelloWithoutLoop {
 static int  count =1;
 public static void M1(){
	 if(count<=10) {
		 System.out.println("Hello");
		 count++;
		 M1();
		 
	 }else {
		 System.exit(0);
	 }
	 
	 
	 
 }
 public static void main(String[] args) {
	M1();
}
}
