//Case 3: When an exception occurs and is handled by the catch block
public class Example3
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("inside the try block");
			
			int data = 65/0;
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception handled");
			System.out.println(e);
		}
		finally
		{
			System.out.println("finally block is executed.");
		}
		System.out.println("When an exception occurs and is handled by the catch block");
	}
}