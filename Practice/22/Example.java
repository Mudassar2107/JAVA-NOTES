class A 
{
	public A()
	{
		System.out.println("Where");
	}
}
class B extends A 
{
	public B()
	{
		this(8);
		System.out.println("Here");
	}
	public B(int k)
	{
		System.out.println("No There");
	}
}
public class Example
{
	public static void main(String[] args)
	{
		B ob = new B();
	}
}