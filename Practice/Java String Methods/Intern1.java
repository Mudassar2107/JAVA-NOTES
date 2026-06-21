public class Intern1
{
	public static void main(String[] args)
	{
		String s1 = "Hello";
		
		// java automatically interns this
		String s2 = "Hello";
		
		// this is same as creating string using string literal
		String s3 = "Hello".intern();
		
		// this will create a new instance of "hello" in memory
		String s4 = new String("Hello");
		
		if(s1 == s2)
		{
			System.out.println("string s1 and s2 are same");
		}
		if(s2 == s3)
		{
			System.out.println("string s2 and s3 are same");
		}
		if(s1 == s4)
		{
			System.out.println("string s3 and s4 are same");
		}
		if(s3 == s4)
		{
			System.out.println("string s3 and s5 are same");
		}
	}
}