public class Charary
{
	public static void main(String[] args)
	{
		String s = "Welcome to beginnersbook.com";
		char[] array = s.toCharArray();
		System.out.println("content of array:");
		for (char c: array)
		{
			System.out.println(c);
		}
	}
}