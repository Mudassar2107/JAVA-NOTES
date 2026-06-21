class A
{
	A()
	{System.out.println("parent class constructor invoked");}
}
class B extends A
{
	B()
{
	//this();
	//super();
	System.out.println("child class constructor invoked");
}
	
	{System.out.println("IIB");}
	
	public static void main(String[] args)
	{
		B b = new B();
	}
}