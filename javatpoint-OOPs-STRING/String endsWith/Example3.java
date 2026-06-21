//Java String endsWith() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s = "Welcome to JavaTpoint";
		
		//the result of the following display statement
		//shows endsWith() consider the case sensitiveness of
		//the characters of a string
		System.out.println(s.endsWith("javaTpoint"));
		System.out.println(s.endsWith("Javatpoint"));
		System.out.println(s.endsWith("JavaTpoint"));
	}
}