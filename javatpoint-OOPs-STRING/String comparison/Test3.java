// By Using (==) operator
class Test3
{
	public static void main(String[] agrs)
	{
		String s1 = "Mudassar";
		String s2 = "Mudassar";
		String s3 = new String("Mudassar");
		System.out.println(s1==s2); // true(becz both refer to same instance)
		System.out.println(s1==s3); // false(becz s3 refers to instance created in noopool)
	}
}