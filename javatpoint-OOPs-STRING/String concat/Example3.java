//Java String concat() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "Hello";
		String s2 = "Javatpoint";
		String s3 = "Reader.";
		// concatentaing space among strings
		String s4 = s1.concat(" ").concat(s2).concat(" ").concat(s3);
		System.out.println(s4);
		// concatentaing special chars
		String s5 = s1.concat("!!!");
		System.out.println(s5);
		String s6 = s1.concat("@").concat(s2);
		System.out.println(s6);
	}
}