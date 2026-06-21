//Java String length() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Mudassar Sayeed";
		if(s1.length()>0)
		{
			System.out.println("String is not empty and length is: "+s1.length());
		}
		s1 = "";
		if(s1.length()==0)
		{
			System.out.println("String is empty now: "+s1.length());
		}
	}
}