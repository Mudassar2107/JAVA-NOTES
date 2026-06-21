class IE
{
	public static void main(String[] args)
	{
		String s1 = "This is a BeginnersBook tutorial";
		String s2 = "Beginners";
		String s3 = "Book";
		String s4 = "Books";
		System.out.println("index of B in s1: "+s1.indexOf('B'));
		System.out.println("index of B in s1 15th char: "+s1.indexOf('B', 15));
		System.out.println("index of B in s1 after 30th char: "+s1.indexOf('B', 30));
		System.out.println("ïndex of string s2 in s1: "+s1.indexOf(s2));
		System.out.println("index of s2 after 15th char: "+s1.indexOf(s2, 15));
		System.out.println("index of string s3: "+s1.indexOf(s3));
		System.out.println("index of strimg s4: "+s1.indexOf(s4));
		System.out.println("index of hardcoded string: "+s1.indexOf("is"));
		System.out.println("index of hardcodedstring after 4th char: "+s1.indexOf("is", 4));
	}
}