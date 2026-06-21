//If the superclass method declares an exception
//Example in case subclass overridden method declares parent exception
class Parent2
{
	void msg()throws ArithmeticException
	{
		System.out.println("parent class exception");
	}
}

public class Example3 extends Parent2
{
	void msg()throws IOException
	{
		System.out.println("child class exception");
	}
	
	public static void main(String[] args)
	{
		Parent2 p = new Example3();
		
		try
		{
			p.msg();
		}
		catch(Exception e)
		{}
	}
}