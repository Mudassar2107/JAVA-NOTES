class Parent1
{
	public static void f2()
	{
		System.out.println("Heya");
	}
}
class Child1 extends Parent1
{
	public static void f2()
	{
		System.out.println("Whatsup");
	}
}
public class Example1
{
	public static void main(String[] args)
	{
		Child1.f2();
	}
}