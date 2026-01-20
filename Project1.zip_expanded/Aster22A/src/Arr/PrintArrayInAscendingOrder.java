package Arr;

import java.util.Iterator;

public class PrintArrayInAscendingOrder {
public static void main(String[] args) {
	
//nt temp=0;
	int [] x= {4,6,2,8,5,1};
	 for (int i = 0; i < x.length; i++) {
		 for (int j = i+1; j < x.length; j++) {
			if(x[i]>x[j]) {
				
				int temp=x[i];
				 x[i]=x[j];
				 x[j]=temp;
						
				
			}
			
		}
		 
	}
	 for (int j = 0; j < x.length; j++) {
		 System.out.print(x[j]+",");
		
	}
	
}
}