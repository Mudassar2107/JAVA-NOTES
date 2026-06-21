class ReplaceAl
{
	public static void main(String[] args)
	{
		String s = "my.com site is beginnersbook.com";
		System.out.println("string after replacing all com with net: ");
		System.out.println(s.replaceAll("com", "net"));
		
		System.out.println("replacing whole string: ");
		System.out.println(s.replaceAll("(.*)beginners(.*)", "welcome"));
	}
}