// abstract class with constructor
abstract class Base1
{
	Base1()
	{
		System.out.println("Base1 constructor called");
	}
	abstract void fun();
}
class Derived1 extends Base1
{
	Derived1()
	{
		System.out.println("Derived1 constructor called");
	}
	void fun()
	{
		System.out.println("Derived1 fun() called");
	}
}
class Main1
{
	public static void main(String[] args)
	{
		Derived1 d = new Derived1();
	}
}