public class Schrs
{
	public static void main(String[] args)
	{
		String s = "this is a string handling tutorial";
		char[] a = new char[6];
		s.getChars(10, 16, a, 0);
		System.out.println("Array Content:" );
		for(char temp: a)
		{
			System.out.println(temp);
		}
		
		char[] a2 = new char[]{'a','a','a','a','a','a','a','a'};
		s.getChars(10, 16, a2, 2);
		System.out.println("Second Array Content:" );
		for(char temp: a2)
		{
			System.out.println(temp);
		}
	}
}