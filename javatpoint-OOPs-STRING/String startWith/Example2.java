//Java String startsWith(String prefix, int offset) Method Example
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Javatpoint";
		System.out.println(s1.startsWith("Ja"));
		
		System.out.println(s1.startsWith("a"));
		System.out.println(s1.startsWith("a",3));
		
	}
}