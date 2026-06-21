//In this example, we also kept the code in a try block that will not throw an exception.
public class Example3
{
	public static void main(String[] args)
	{
		try
		{
			int data = 60/0;
			System.out.println("may throw exception");
		}
		
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
	}
}