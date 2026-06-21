//In this example, along with try block, we also enclose exception code in a catch block.
public class Example7
{
	public static void main(String[] args)
	{
		try
		{
			int data = 65/0;
		}
		catch(ArithmeticException e)
		{
			int data = 65/0;
			
		}
		
		System.out.println("rest of the code");
	}
}