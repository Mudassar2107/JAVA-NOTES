//Java String replaceAll() example: replace word
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "My name was Khan. My name was Peter. My name was Harry";
		String rs = s1.replaceAll("was","is");
		System.out.println(rs);
	}
}