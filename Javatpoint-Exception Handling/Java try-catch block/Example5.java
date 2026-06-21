//Let's see an example to print a custom message on exception.
public class Example5
{
	public static void main(String[] args)
	{
		try
		{
		  int data = 98/0;
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		System.out.println("Can't divided by zero");
	}
}