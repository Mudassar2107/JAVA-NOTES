//we handle the exception using the parent class exception.
public class Example4
{
	public static void main(String[] args)
	{
		try
		{
			int data = 72/0;
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		System.out.println("we handle the exception using the parent class exception.");
	}
}