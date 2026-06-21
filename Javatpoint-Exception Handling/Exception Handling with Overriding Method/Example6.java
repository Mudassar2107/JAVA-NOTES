//Example in case subclass overridden method declares no exception
import java.io.*;
class Parent5
{
	void msg()throws Exception
	{
		System.out.println("parent class exception");
	}
}

public class Example6 extends Parent5
{
	void msg()
	{
		System.out.println("child class exception");
	}
	
	public static void main(String[] args)
	{
		Parent5 p = new Example6();
		
		try
		{
			p.msg();
		}
		catch(Exception e)
		{}
	}
}