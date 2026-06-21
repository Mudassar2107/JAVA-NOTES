//Solution by exception handling
public class Example2
{
	public static void main(String[] args)
	{
		try
		{
			int data = 50/0;
		}
		catch(ArithmeticException f)
		{
			System.out.println(f);
		}
		
		System.out.println("Solution by exception handling");
	}
}