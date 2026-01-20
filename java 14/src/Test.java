
public class Test {
static
{
System.out.println("this is static block");	
}	
public Test()
{
	System.out.println("I am in constructor method");
}
{
System.out.println("this is Instence block");	
}
public static void main (String args[])
{
System.out.println("I am in main method");
Test t=new Test();

}
}
