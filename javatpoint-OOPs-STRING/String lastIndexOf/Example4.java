//Java String lastIndexOf(String substring, int fromIndex) Method Example
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = "This is lastIndexOf of example";
		int index = s1.lastIndexOf("of",26);
		System.out.println(index);
		index = s1.lastIndexOf("of",10);
		System.out.println(index);
	}
}