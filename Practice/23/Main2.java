// abstract class without any abstract method
abstract class Base2
{
	void fun()
	{
		System.out.println("Base fun called");
	}
}
class Derived2 extends Base2
{}
class Main2
{
	public static void main(String []args)
	{
		Derived2 d = new Derived2();
		d.fun();
	}
}