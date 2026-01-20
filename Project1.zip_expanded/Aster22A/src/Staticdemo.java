
public class Staticdemo {
      static int x= 10;
      static int y=20;
	public static void main(String[] args) {
		
		Staticdemo sd=new Staticdemo();
		Staticdemo sd1=new Staticdemo();
		Staticdemo sd2=new Staticdemo();
		
		sd.x=sd1.x+10;//20
		sd1.x= sd.x+sd.y;//10+20=30
		
		System.out.println(sd2.x);
	}
}