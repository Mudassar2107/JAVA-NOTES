//Java String contains() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String str = "Hello Javatpoint Learners";
		boolean isContains = str.contains("Javatpoint");
		System.out.println(isContains);
		// Case Sensitive
		System.out.println(str.contains("javatpoint"));
	}
}