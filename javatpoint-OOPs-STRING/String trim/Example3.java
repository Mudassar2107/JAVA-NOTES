//Java String trim() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "ABCD";
		
		if((s1.trim()).length()>0)
		{
			System.out.println("The string contains characters other than white spaces\n");
		}
		else
		{
			System.out.println("The string contains only white spaces\n");
		}
		
		s1 = "  ";
		
		if((s1.trim()).length()>0)
		{
			System.out.println("The string contains characters other than white spaces\n");
		}
		else
		{
			System.out.println("The string contains only white spaces\n");
		}
	}
}