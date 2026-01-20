package com.Super.Keyword;

public class Child extends Parent {
	
	

	public void m2() {
		
		System.out.println("I am a variable of Parent="+super.Age);//Call to Variable 
	}

	
	public void m3() {
		super.m1(); ////////////////Call to Method
		
	}
	
	public Child () {
		
		super ();///////////////////Call to Constructor
	}

	
	public static void main(String[] args) {
		Child C= new Child();
		C.m2();
		C.m3();
		
		
	}
}

