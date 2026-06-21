//Java String indexOf(String substring, int fromIndex) Method Example
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = "My name is Mudassar";
		
		int index = s1.indexOf("Mudassar",10);
		System.out.println("index of substring: "+index);
		
		index = s1.indexOf("Mudassar",20);
		System.out.println("index of substring: "+index);
	}
}