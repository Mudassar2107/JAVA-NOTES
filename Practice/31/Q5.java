class Q5
{
	public static void main(String[] args)
	{
		String s1 = new String("Computer");
		String s2 = new String("computer");
		int y = s1.compareTo(s2);
		if (y==0)
		System.out.println("Strings are same");
		else if(y>0)
		System.out.println("Opposite to dictionary order");
		else
		System.out.println("Dictionary order");
	}
}