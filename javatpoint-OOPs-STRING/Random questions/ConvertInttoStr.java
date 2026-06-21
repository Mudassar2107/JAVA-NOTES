//convert Integer to String
public class ConvertInttoStr
{
	public static void main(String[] args)
	{
		// 1st way
		int x = 5;
		String s1 = Integer.toString(x); // using Integer.toString()
		
		System.out.println(s1);
		
		//2nd way
		String s2 = String.valueOf(x);// Integer.valueOf()
		
		System.out.println(s2);
	}
}