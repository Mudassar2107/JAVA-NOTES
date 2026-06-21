class A
{
	A()
	{System.out.println("parent class constructor invoked");}
}
class B2 extends A
{
	B2()
{
	super();
	System.out.println("child class constructor invoked");
}
B2(int x)
{
	super();
	System.out.println("child class constructor invoked"+x);
}
	
	{System.out.println("IIB");}
	
	public static void main(String[] args)
	{
		B2 b1 = new B2();
		B2 b2 = new B2(30);
	}
}