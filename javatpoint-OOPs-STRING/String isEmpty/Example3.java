//Empty Vs. Null Strings (the output gives exception)
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = null;
		
		if(s1.isEmpty())
		{
			System.out.println("The string is null");
		}
		else
		{
			System.out.println("The string is not null");
		}
	}
}