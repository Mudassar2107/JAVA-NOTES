// By Using equals() Method
class Test1
{
	public static void main(String[] agrs)
	{
		String s1 = "Mudassar";
		String s2 = "Mudassar";
		String s3 = new String("Mudassar");
		String s4 = "Manish";
		System.out.println(s1.equals(s2));
		System.out.println(s2.equals(s3));
		System.out.println(s3.equals(s4));
	}
}