class Contain2
{
	public static void main(String[] args)
	{
		String s1 = "Just a Simple STRING";
		String s2 = "string";
		// converting both the strings to lower case for case insensitive checking
		System.out.println(s1.toLowerCase().contains(s2.toLowerCase()));
		
		// you can also the upper case method for the purpose.
		System.out.println(s1.toUpperCase().contains(s2.toUpperCase()));
	}
}