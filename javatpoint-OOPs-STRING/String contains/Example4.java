//Java String contains() Method Example 4
public class Example4
{
	public static void main(String[] args)
	{
		String str = "Welcome to Jurasic World";
		
		if(str.contains(null))
		{
			System.out.println("Inside the if block");
		}
		else
		{
			System.out.println("Inside the else block");
		}
	}
}