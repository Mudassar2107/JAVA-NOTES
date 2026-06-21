class EI
{
	public static void main(String[] args)
	{
		String s1 = new String("Apple");
		String s2 = new String("MANGO");
		String s3 = new String("APPLE");
		System.out.println("s1 equals to s2: "+s1.equalsIgnoreCase(s2));
		System.out.println("s1 equals to s3: "+s1.equalsIgnoreCase(s3));
		System.out.println("s1 equals to Apple: "+s1.equalsIgnoreCase("Apple"));  
		System.out.println("s1 equals to Welcome: "+s1.equalsIgnoreCase("Welcome"));  
		System.out.println("s2 equals to mango: "+s2.equalsIgnoreCase("mango"));
	}
}