// equals() and equalsIgnoreCase() 
class E 
{
	public static void main(String[] args)
	{
		String s1 = new String("Hello");
		String s2 = new String("Hi");
		String s3 = new String("hello");
		System.out.println("s1 equals to s2: "+s1.equals(s2));
		System.out.println("s1 equals to s3: "+s1.equals(s3));
		System.out.println("s1 equals to Welcome: "+s1.equals("Welcome"));
		System.out.println("s1 equals to Hello: "+s1.equals("Hello"));
		System.out.println("s1 equals to hello: "+s1.equals("hello"));
	}
}