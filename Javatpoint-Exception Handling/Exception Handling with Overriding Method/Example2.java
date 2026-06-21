//If the superclass method does not declare an exception but subclass can declare unchecked exception
class Parent1
{
	void msg()
	{
		System.out.println("parent class");
	}
}

public class Example2 extends Parent1
{
	void msg()throws ArithmeticException
	{
		System.out.println("child class exception");
	}
	
	public static void main(String[] args)
	{
		Parent1 p = new Example2();
	    p.msg();
	}
}