//Java String concat() method example
public class Example1
{
	public static void main(String[] args)
	{
		String s1 = "java string";
		// the string s1 does not get changed even though it is invoke the method
		// concat() as it is immutable therefore the explicit assignment is required here
		s1.concat("is immutable");
		System.out.println(s1);
		s1 = s1.concat(" is immutable so assign it explicit");
		System.out.println(s1);
	}
}