//Java String isEmpty() method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "";
		String s2 = "Javatpoint";
		
		if(s1.length() ==  0 || s1.isEmpty())
			System.out.println("String is empty");
		else
			System.out.println("String s1 literal");
		
		if(s2.length() == 0 || s2.isEmpty())
			System.out.println("String is empty");
		else
			System.out.println(s2);
	}
}