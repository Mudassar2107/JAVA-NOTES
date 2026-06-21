class LI
{
	public static void main(String[] args)
	{
		String s = "beginnersbook is for beginners";
		char c1 = 'b';
		char c2 = 's';
		String ss = "beginners";
		int posOfB = s.lastIndexOf(c1);
		int posOfS = s.lastIndexOf(c2);
		int posOfSS = s.lastIndexOf(ss);
		System.out.println(posOfB);
		System.out.println(posOfS);
		System.out.println(posOfSS);
	}
}