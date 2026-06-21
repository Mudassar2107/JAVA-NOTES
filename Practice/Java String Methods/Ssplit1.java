public class Ssplit1
{
	public static void main(String[] args)
	{
		// this is out input string
		String s = "bbaaccaa";
		
		// Splitting with limit as 0
		String a2[] = s.split("a", 0);
		System.out.println("zero limit split:");
		for (String s2: a2)
		{
			System.out.println(s2);
		}
		
		// Splitting with -ve limit 
		String a1[] = s.split("a", -1);
		System.out.println("-ve limit split:");
		for (String s1: a1)
		{
			System.out.println(s1);
		}
		
		System.out.println("End of program");
	}
}