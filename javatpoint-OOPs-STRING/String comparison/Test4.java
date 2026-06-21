// By Using compareTo() Method
class Test4
{
	public static void main(String[] agrs)
	{
		String s1 = "Mudassar";
		String s2 = "Mudassar";
		String s3 = "Manish";
		System.out.println(s1.compareTo(s2)); //0
		System.out.println(s1.compareTo(s3)); //1 bcz(s1>s3)
		System.out.println(s3.compareTo(s1)); //-1 bcz(s1<s3)
	}
}