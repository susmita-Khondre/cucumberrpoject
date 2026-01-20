package Arr;

public class DuplicateNum {
public static void main(String[] args) {
	int []x= {1,3,5,7,9,3,5};
	for (int i = 0; i < x.length; i++) {
		for (int j = i+1; j < x.length; j++) {
			
			if(x[i]==x[j]) {
				System.out.println("Number is duplicate= "+x[i]);
			}
			
		}
		
	}
	
}
}
