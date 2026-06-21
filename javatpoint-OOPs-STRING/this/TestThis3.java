class A
{
	A()
	{
		System.out.println("hello one");
	}
	A (int x)
	{
		this();
		System.out.println(x);
	}
}
class TestThis3
{
	public static void main(String[] args)
	{
		A a = new A(100);
	}
}