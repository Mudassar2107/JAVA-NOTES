class EW
{
	public static void main(String[] args)
	{
		String s1 = "this is a test string";
		String s2 = "test abc";
		boolean v1 = s1.endsWith("string");
		boolean v2 = s1.endsWith("abc");
		boolean v3 = s2.endsWith("string");
		boolean v4 = s2.endsWith("abc");
		System.out.println("s1 ends with string: "+v1);
		System.out.println("s1 ends with abc: "+v2);
		System.out.println("s2 ends with string: "+v3);
		System.out.println("s2 ends with abc: "+v4);
	}
}