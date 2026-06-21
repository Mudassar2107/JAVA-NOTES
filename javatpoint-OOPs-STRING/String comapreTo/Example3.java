//Java String compareTo(): case sensitive
public class Example3
{
	public static void main(String[] args)
	{
		//uppercase
		String s1 = "INDIA IS MY COUNTRY";
		
		//lowercase
		String s2 = "india is my country";
		
		System.out.println(s1.compareTo(s2));
	}
}