//StringBuffer insert() Method
class Test2
{
	public static void main(String[] args)
	{
		StringBuffer sb = new StringBuffer("Hello ");
		sb.insert(5," Ajaz"); // now original string is changed
		System.out.println(sb);
	}
}