//Java String substring() Method Example 2
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Mudassarsayeed";
		
		String sb1 = s1.substring(0);
		System.out.println(sb1);
		
		String sb2 = s1.substring(5,10);
		System.out.println(sb2);
		
		String sb3 = s1.substring(5,15);
		System.out.println(sb3);
	}
}