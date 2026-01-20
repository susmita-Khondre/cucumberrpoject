package Arr;

public class Arrayintersectelement {
	public static void main(String[] args) {

		int[] x = { 1, 4, 6, 8, 9 };
		int[] y = { 2, 4, 7, 0, 5 };

		for (int i = 0; i < x.length; i++) {
			for (int j = 0; j < y.length; j++) {

				if (x[i] == y[j]) {

					System.out.println("this lements are intersect of each other= " + x[i]);
				}

			}

		}

	}

}
