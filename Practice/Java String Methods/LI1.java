class LI1
{
	public static void main(String[] args)
	{
		String s1 = "This is BeginnersBook tutorial";
		String s2 = "Beginners";
		String s3 = "Book";
		String s4 = "Books";
		System.out.println("last 'B' in s1: "+s1.lastIndexOf('B'));
		System.out.println("last 'B' in s1 whose index<=15: "+s1.lastIndexOf('B', 15));
		System.out.println("last 'B' in s1 whose index<=30: "+s1.lastIndexOf('B', 30));
		System.out.println("last occurrence of s2 in s1: "+s1.lastIndexOf(s2));
		System.out.println("last occurrence of s2 in s1 before 15: "+s1.lastIndexOf(s2, 15));
		System.out.println("last occurrence of s3 in s1: "+s1.lastIndexOf(s3));
		System.out.println("last occurrence of s4 in s1: "+s1.lastIndexOf(s4));
		System.out.println("last occurrence of 'is' in s1: "+s1.lastIndexOf("is"));
		System.out.println("last occurrence of 'is' in s1 before 4: "+s1.lastIndexOf("is", 4));
	}
}