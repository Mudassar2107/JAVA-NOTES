//Java String endsWith() Method Example 5
public class Example5
{
	public static void main(String[] args)
	{
		if("Welcome to Javatpoint".endsWith(""))
		{
			System.out.println("Inside the if block");
		}
		else
		{
			System.out.println("Inside the else block");
		}
		
		if("Welcome to Javatpoint".endsWith("point"))
		{
			System.out.println("Inside the if block");
		}
		else
		{
			System.out.println("Inside the else block");
		}
		
		if("Welcome to Javatpoint".endsWith("xyz"))
		{
			System.out.println("Inside the if block");
		}
		else
		{
			System.out.println("Inside the else block");
		}
	}
}