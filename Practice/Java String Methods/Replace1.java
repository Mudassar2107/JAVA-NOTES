class Replace1
{
	public static void main(String[] args)
	{
		String s = new String("Site is beginnersbook.com");
		
		System.out.println("string after replacing com with net :");
		System.out.println(s.replaceFirst("com", "net"));
		
		System.out.println("string after replacing site name :");
		System.out.println(s.replaceFirst("beginners(.*)", "abc.com"));
	}
}