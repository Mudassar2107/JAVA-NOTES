//Java String length() Method Example 4
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = " Welcome to Javatpoint ";
		int sizeWithWhiteSpaces = s1.length();
		
		System.out.println("In the String: " + "" + s1 + "");
		
		s1 = s1.replace(" ","");
		int sizeWithoutWhiteSpaces = s1.length();
		
		int noOfWhiteSpaces = sizeWithWhiteSpaces - sizeWithoutWhiteSpaces;
		
		System.out.print("Total number of whitespaces present are: " + noOfWhiteSpaces);
	}
}