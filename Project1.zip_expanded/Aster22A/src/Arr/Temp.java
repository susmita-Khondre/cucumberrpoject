package Arr;

public class Temp {
public static void main(String[] args) {
	int []x= {1,2,3,5};
	int total=0;
	int sum=0;
	int MissingNum=0;
	for (int i = 1; i <=5; i++) {
		total=i+total;
		
	}
	System.out.println(total);
	for (int j = 0; j < x.length; j++) {
		sum=x[j]+sum;
		
		
	}
	System.out.println(sum);
	MissingNum=total-sum;
	System.out.println(MissingNum);
}



}
