import java.util.Iterator;

public class PrimeNumber {
	public static void main(String[] args) {
		
		int num = 1;
		while (num <= 100) {
			int count = 0;
			for (int i = 1; i <= num; i++) {
				if (num % i == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println("number is prime number= "+num);
			} else {
				//.out.println("number is not prime "+num);

			}
			num++;
		}
		

	}
}
