//Example in case subclass overridden method declares subclass exception
class Parent4
{
	void msg()throws Exception
	{
		System.out.println("parent class exception");
	}
}

public class Example5 extends Parent4
{
	void msg()throws ArithmeticException
	{
		System.out.println("child class exception");
	}
	
	public static void main(String[] args)
	{
	Parent4 p = new Example5();
	
	try
	{
		p.msg();
	}
	catch(Exception e)
	{}
	}
}