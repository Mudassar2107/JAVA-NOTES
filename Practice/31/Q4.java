class Q4
{
	public static void main(String[] args)
	{
		String s1 = new String("Computer");
		String s2 = new String("computer");
		if (s1.equalsIgnoreCase(s2))
		System.out.println("Strings are same");
		else
		System.out.println("Strings are not same");
	}
}