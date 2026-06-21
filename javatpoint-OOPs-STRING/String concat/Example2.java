//ava String concat() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Hello ";
		String s2 = "Javatpoint ";
		String s3 = "Reader.";
		// concatentaing one string
		String s4 = s1.concat(s2);
		System.out.println(s4);
		// concatentaing multiple string
		String s5 = s1.concat(s2).concat(s3);
		System.out.println(s5);
	}
}