//Java String getChars() Method Example 1
public class Example1
{
	public static void main(String[] args)
	{
		String s1 = "hello javatpoint how are you";
		char[] ch = new char[10];
		try
		{
			s1.getChars(6,16,ch,0);
			System.out.println(ch);
		}
		catch (Exception e)
			{System.out.println(e);}
	}
}