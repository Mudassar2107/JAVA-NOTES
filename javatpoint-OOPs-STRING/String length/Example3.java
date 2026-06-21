//Java String length() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "Welcome to Javatpoint";
		int size = s1.length();
		System.out.println("Reverse of the string: " + "" + s1 + "" + " is");
		for(int i=0; i<size; i++)
		{
			System.out.print(s1.charAt(s1.length() - i - 1));
		}
	}
}