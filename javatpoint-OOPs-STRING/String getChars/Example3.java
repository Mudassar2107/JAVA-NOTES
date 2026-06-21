//Java String getChars() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "Welcome to Javatpoint";
		char[] ch = new char[25];
		
		// start and end indices are same
		int srcBeginIndex = 11;
		int srcEndIndex = 11;
		int dstBeginIndex = 2;
		
		try
		{
			s1.getChars(srcBeginIndex,srcEndIndex,ch,dstBeginIndex);
			System.out.println(ch);
		}
		catch (Exception e)
		{System.out.println(e);}
		
		System.out.println("The getChars method print nothing as start and indices are equal.");
	}
}