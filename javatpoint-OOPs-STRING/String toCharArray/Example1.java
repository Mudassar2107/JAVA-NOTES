//Java String toCharArray() method example
public class Example1
{
	public static void main(String[] args)
	{
		String s1 = "Hello";
		char ch[] = s1.toCharArray();
		for(int i=0; i<ch.length; i++)
		{
			System.out.print(ch[i]);
		}
	}
}