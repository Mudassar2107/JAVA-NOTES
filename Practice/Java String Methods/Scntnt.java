public class Scntnt 
{
	public static void main(String[] args)
	{
		String s1 = "First String";
		String s2 = "Second String";
		StringBuffer s3 = new StringBuffer("Second String");
		StringBuffer s4 = new StringBuffer("First String");
		System.out.println("s1 equals to s3:"+s1.contentEquals(s3)); 
		System.out.println("s2 equals to s3:"+s2.contentEquals(s3));
		System.out.println("s1 equals to s4:"+s1.contentEquals(s4));
		System.out.println("s2 equals to s4:"+s2.contentEquals(s4));
	}
}