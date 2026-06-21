//Java String startsWith() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "Tokyo Olympics";
		
		if(s1.startsWith(""))
		{
			System.out.println("The string starts with the empty string.");
		}
		else
		{
			System.out.println("The string does not starts with the empty string.");
		}
	}
}