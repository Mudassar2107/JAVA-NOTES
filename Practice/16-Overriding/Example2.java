//Overriding
class A
{
	public void f1(int x)
	{
		System.out.println("Class A");
	}
}
class B
{
	public void f1(int x)
	{
		System.out.println("Class B");
	}
}
public class Example2
{
	public static void main(String[] args)
	{
		B e2 = new B();
		e2.f1(0);
	}
}