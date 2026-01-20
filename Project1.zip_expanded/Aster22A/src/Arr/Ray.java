package Arr;



public class Ray{
	
	public static void main(String[] args) {
		int x[]={1,2,3,4};
		int temp=x[0];
		int lastelement=x[0];
		
		int firstelement=x[0];
		
			while(firstelement<lastelement) {
			temp=firstelement;
			firstelement=lastelement;
			lastelement=temp;
			
			firstelement++;
			//lastelement--;
			
			
			}
			System.out.println(lastelement);
			}
		
	
}
		
		
	


		




	
	