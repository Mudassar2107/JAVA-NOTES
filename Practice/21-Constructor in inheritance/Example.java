class A
{
	int a;
	public A()
	{
		System.out.println("Mudassar");
	}
}
class B extends A
{
	int b;
	public B()
	{
		System.out.println("Adnan");
	}
}
class Example
{
	public static void main(String[] args)
	{
		B obj=new B();
	}
}