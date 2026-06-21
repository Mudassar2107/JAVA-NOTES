// abstract class with a final method
abstract class Base3
{
	final void fun()
	{
		System.out.println("Derived fun called");
	}
}
class Derived3 extends Base3
{}
class Main3
{
	public static void main(String []args)
	{
		Base3 b = new Derived3();
		b.fun();
	}
}