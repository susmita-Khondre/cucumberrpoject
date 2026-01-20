package Arr;

public class FindDuplicateNumberFromArray {

	public static void main(String[] args) {
		int [] x= {3,5,6,2,8,1,3};
		
		for (int i = 0; i < x.length; i++) {
			for (int j = i+1; j < x.length; j++) {
				if(x[i]==x[j]) {
					
					System.out.println(x[i]);
				}
				
			}
			
		}
	}
}
	