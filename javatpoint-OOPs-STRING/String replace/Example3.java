//Java String replace() Method Example 3
public class Example3
{
	public static void main(String[] args)
	{
		String s1 = "oooo-noooo";
		String rs = s1.replace("n","h");
		System.out.println(rs);
		rs = s1.replace("h","n");
		System.out.println(rs);
	}
}