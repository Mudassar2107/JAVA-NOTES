//StringBuffer replace() Method
class Test3
{
	public static void main(String[] args)
	{
		StringBuffer sb = new StringBuffer("Hello");
		sb.replace(1,3,"EL");
		System.out.println(sb);
	}
}