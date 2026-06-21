//Java String replace() Method Example 4(throws exception)
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = "Heya There.";
		int size = s1.length();
		
		System.out.println(s1);
		String target = null;
		
		s1 = s1.replace(target,"There");
		System.out.println(s1);
	}
}