//Java String replaceAll() Method Example 4
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = "I'm learning Java from javatpoint website.";
		System.out.println(s1);
		
		String regex = "\\";
		
		s1 = s1.replaceAll(regex,"javatpoint");
		
		System.out.println(s1);
	}
}