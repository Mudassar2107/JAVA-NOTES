//Java String replaceAll() example: remove white spaces
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "My name is Khan. My name is Peter. My name is Harry.";
		String rs = s1.replaceAll("\\s","");
		System.out.println(rs);
	}
}