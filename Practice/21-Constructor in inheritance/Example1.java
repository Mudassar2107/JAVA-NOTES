class A
{
	int a;
	public A(int x)
	{
		a=x;
		System.out.println("Where");
	}
}
class B extends A
{
	int b;
	public B()
	{
		super(5);
		System.out.println("Here");
	}
}
class Example1
{
	public static void main(String[] args)
	{
		B obj=new B();
	}
}