//Example of Method Overloading with TypePromotion
public class Example6
{
	void sum(int a, long b)
	{
		System.out.println(a+b);
	}
	void sum(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
	public static void main(String[] args)
	{
		Example6 e6 = new Example6();
		e6.sum(56,44);
		e6.sum(56,44,120);
	}
}