package Arr;

import java.util.Arrays;
import java.util.Iterator;

public class CheckIf2ArrayEqualsOrNot {
	public void m1() {
		int []x= {1,2,3,4,5};
		int []y= {1,2,3,4,5};
		
		if(Arrays.equals(x, y)){
			
			System.out.println("Same");
		}else
		System.out.println("Different");
		
	}

	public void m2() {
		  int []x= {1,3,5,7};
			int [] y= {1,3,5,7};
			int count=0;
			for (int i = 0; i < x.length; i++) {
				for(int j=0;j<y.length;j++) {
					if(x[i]==y[j]) {
					count++;
					break;
				}
				}
		    }if(count==x.length){
		        System.out.print("both arrays are same");
		    }else{
		        System.out.print("Arrays are not same");
		    }

	}
	
public static void main(String[] args) {
	
}
}
