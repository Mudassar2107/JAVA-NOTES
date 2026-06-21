public class Ssplit
{
	public static void main(String[] args)
	{
		// this is out input string
		String s = "09/03/2021";
		
		System.out.println("split(String regex):");
		// here we are using 1st variation of java string split method
		// which splits the string into substring based on the regular 
		// expression, there is no limit on the substrings
		
		String array[] = s.split("/");
		for (String temp: array)
		{
			System.out.println(temp);
		}
		
		// using 2nd variation of split method here. Since the limit is passed
		// as 2, this method would only produce two substrings.

		System.out.println("split(String regex, int limit) with limit=2:");
		String array2[] = s.split("/", 2);
		for (String temp: array2)
		{
			System.out.println(temp);
		}
		System.out.println("split(String regex, int limit) with limit=0:");
		String array3[] = s.split("/", 0);
		for(String temp: array3)
		{
			System.out.println(temp);
		}
		
		// when we pass limit as -ve. the split method works same as the 1st variation
		// bcuz -ve limit says that the method returns substrings with no limit.
		System.out.println("split(String regex, int limit) with limit=-5:");
		String array4[] = s.split("/", -5);
		for(String temp: array4)
		{
			System.out.println(temp);
		}
	}
}