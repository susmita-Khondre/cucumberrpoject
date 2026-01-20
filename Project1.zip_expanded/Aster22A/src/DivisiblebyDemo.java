import java.util.Scanner;

public class DivisiblebyDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter numbers=");
		int x=sc.nextInt();
			if (x%3==0 && x%5==0) {
				System.out.print(x +"is divisible by both 3 & 5");
				
			}else if (x%5==0) {
					System.out.print(x +"is divisible by 5 ");
			}else if
				(x%3==0) {
				
				System.out.print(x +"is divisible by 3 ");
			}
			

	}

}
