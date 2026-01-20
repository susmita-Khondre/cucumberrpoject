package Arr;

public class FindLargestNumberFromArray {
	public static void main(String[] args) {
		
    int [] x= {13,9,4,78,276};
    int Max =x[0];
	
	int Min =x[0];
    for (int i = 0; i < x.length; i++) {
    	
    	if(Max<x[i]) {
    		Max=x[i];
    	}
    	else if (Min>x[i]) {
    		Min=x[i];
    	}
    	
    	
    }
    System.out.println("Maximum Number="+Max);
    System.out.println("Minimum Number="+Min);
   
	                             }
}