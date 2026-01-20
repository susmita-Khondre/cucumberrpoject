
public class InstanceVarible {

 int x=10;
 int y=20;
	
 public static void m1(){
	 
	 int z=23;
	 System.out.println(z);
 }
	
 
	public static void main(String[]args) {
		InstanceVarible t1=new InstanceVarible();
		InstanceVarible t2=new InstanceVarible();
		InstanceVarible t3=new InstanceVarible();
		
		t1.x=t1.x+5;//
		t2.x=t1.x+15;//
		
		
		System.out.println(t3.x);
		
		
		
		
		
}
}
