public class CI2
{
	public static void main(String[] args)
	{
		// uppercase
		String s1 = "HELLO";
		
		// lowercase
		String s2 = "hello";
		
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareToIgnoreCase(s2));
	}
}