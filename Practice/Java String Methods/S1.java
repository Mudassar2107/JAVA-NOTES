class S1
{
	public static void main(String[] args)
	{
		String s = "quick brown fox jumps over the lazy dog";
		System.out.println("String s starts with quick:" +s.startsWith("quick"));
		System.out.println("String s starts with brown: "+s.startsWith("brown"));
		System.out.println("substring of s(starting from 6th index) has brown prefix: "+s.startsWith("quick", 6));
		System.out.println("substring of s(starting from 6th index) has quick prefix: "+s.startsWith("quick", 6));
	}
}