abstract class Base
{
	abstract void fun();
}
class Derived extends Base
{
	void fun()
	{
		System.out.println("Derived fun() called");
	}
}
class Main
{
	public static void main(String []args)
	{
	
	// uncommenting the fillowing line will cause compiler error as the
	// line tries to create an instance of abstract class.
	// base b= new base();
	
	// we can have reference of base type.
	Base b = new Derived();
	b.fun();
	}
}