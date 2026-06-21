//Java finally Example
public class Example2
{
	public static void main(String[] args)
	{
		try
		{
			System.out.println("Inside the try block");
			
			int data = 64/0;
			System.out.println(data);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception Handled");
			System.out.println(e);
		}
		
		finally
		{
			System.out.println("finally block is always executed");
		}
		
		System.out.println("rest of the code");
	}
}