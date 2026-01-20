package com.Overloading;

public class Calculator {
	
		 public int add(int x, int y) {
			  return x+y;
		  }
		 
		  public int add(int x, int y,int z) {
			  return x+y+z;
		  }
		 
		  public int add(int...x) {
			  int result=0;
			 for (int i = 0; i < x.length; i++) {
				 result=result+x[i];
				System.out.println(x[i]);
			}
			  
			
			return result;
			
			  
		  }

	}

