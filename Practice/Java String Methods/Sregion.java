public class Sregion
{
	public static void main(String[] args)
	{
		String s1 = "Hello, How are you";
		String s2 = "How";
		String s3 = "HOW";
		
		System.out.println("result of test1: " );
		System.out.println(s1.regionMatches(7, s2, 0, 3));
		
		System.out.println("result of test2");
		System.out.println(s1.regionMatches(7, s3, 0, 3));
		
		System.out.println("result of test3: " );
		System.out.println(s1.regionMatches(true, 7, s3, 0, 3));
	}
}