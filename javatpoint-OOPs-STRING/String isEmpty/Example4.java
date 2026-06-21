//Empty Vs. Null Strings (using == operator to avoid exception)
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = null;
		
		if(s1 == null)
		{
			System.out.println("The string is null");
		}
		else
		{
			System.out.println("The string is not null");
		}
	}
}