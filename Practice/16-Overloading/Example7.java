//Example of Method Overloading with Type Promotion if matching found
public class Example7
{
	void sum(int x, int y)
	{
		System.out.println("int arg method invoked");
		System.out.println(x+y);
	}
	void sum(long x, long y)
	{
		System.out.println("long arg method invoked");
		System.out.println(x+y);
	}
	public static void main(String[] args)
	{
		Example7 e7 = new Example7();
		e7.sum(65,85);
		e7.sum(65L,85L);
	}
}