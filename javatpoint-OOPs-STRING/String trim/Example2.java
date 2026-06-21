//Java String trim() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Hello java string  ";
		System.out.println("Length of string s1: "+s1.length());
		System.out.println(s1);
		
		String tr = s1.trim();
		System.out.println("Length of string s2: "+tr.length());
		System.out.println(tr);
	}
}