class Contain1
{
	public static void main(String[] args)
	{
		String s = "This is an example of contains()";
		// usinbg the contains() method in the if-else statement, since
		// this method returns the bollean value, it can be used
		// as a condition in if-else
		
		if (s.contains("Example"))
		{
			System.out.println("the word example is found in given string");
		}
		else
		{
			System.out.println("the word example is not found in the string");
		}
	}
}