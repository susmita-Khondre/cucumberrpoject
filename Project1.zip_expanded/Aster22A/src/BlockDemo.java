
public class BlockDemo {
	
	{
		int x=20;
		System.out.println("I am Instance Block="+x);
	}
	static{
		int x=10;
		System.out.println("I am static Block="+x);
	}
	
	public static void main(String[] args) {
		BlockDemo b=new BlockDemo();
		
		{
			int x=10;
			System.out.println("I am local Block="+x);
		}

	}

}
