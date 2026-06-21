//convert String to Integer
public class ConvertStrtoInt
{
	public static void main(String[] args)
	{
		// 1st way
		String s1 = "5";
		int result1 = Integer.parseInt(s1); // using Integer.parseInt()
		
		System.out.println(result1);
		
		//2nd way
		String s2 = "5";
		Integer result2 = Integer.valueOf(s2); // Integer.valueOf()
		
		System.out.println(result2);
	}
}