package Arr;



	import java.util.Scanner;
	public class Star{
		public static void main(String[]args){
			for(int line=1;line<=4;line++){
				for(int space=4;space>=line;space--){
					System.out.print(" ");	
				}
				for (int ast=1; ast<=line; ast++){
					System.out.print("* ");
				}
					System.out.println(" ");	
			}

			for(int line=1;line<=4;line++){
				for(int space=0;space<=line;space++){
					System.out.print(" ");	
				}
				for (int ast=3; ast>=line; ast--){
					System.out.print("* ");
				}
					System.out.println(" ");	
			}
			}
			

	}
	