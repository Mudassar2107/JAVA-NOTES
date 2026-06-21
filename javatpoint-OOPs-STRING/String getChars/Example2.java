//Java String getChars() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Welcome to Javatpoint";
		char[] ch = new char[15];
		try
		{
			s1.getChars(1,26,ch,0);
			System.out.println(ch);
		}
		catch (Exception e)
		{System.out.println(e);}
	}	
}