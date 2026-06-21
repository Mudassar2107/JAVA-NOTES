//Example in case subclass overridden method declares same exception
class Parent3
{
	void msg()throws Exception
	{
		System.out.println("parent class exception");
	}
}

public class Example4 extends Parent3
{
	void msg() throws Exception
	{
		System.out.println("child class exception");
	}
	
	public static void main(String[] args)
	{
		Parent3 p = new Example4();
		
		try
		{
			p.msg();
		}
		catch(Exception e)
		{}
	}
}