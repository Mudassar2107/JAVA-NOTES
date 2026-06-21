//When an exception occurr but not handled by the catch block
public class Example2
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("inside the try block");
			
			int data = 65/0;
		}
		catch(NullPointerException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("finally block is executed.");
		}
		System.out.println("rest of the code");
	}
}