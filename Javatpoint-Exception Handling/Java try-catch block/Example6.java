//Let's see an example to resolve the exception in a catch block.
public class Example6
{
	public static void main(String[] args)
	{
		int i = 65;
		int j = 0;
		
		int data;
		
		try
		{
			data = i/j;
		}
		catch(Exception e)
		{
			System.out.println(i/(j+2));
		}
		System.out.println("resolving the exception in a catch block.");
	}
}