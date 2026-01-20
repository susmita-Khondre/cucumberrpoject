package com.Overloading;

public class Child {

	
	private void M1(int x) {
		System.out.println("I am int");
	}
	
    public void M1(float x) {
    	System.out.println("I am float");
		
	}
    public static void main(String[] args) {
		Child C=new Child();
		C.M1(0);
	}
}
